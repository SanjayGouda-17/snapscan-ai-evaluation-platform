import json
import logging
import asyncio
from confluent_kafka import Consumer, KafkaError
from app.core.config import settings
from app.core.database import SessionLocal
from app.models.database_models import Submission, Evaluation, EvaluationJob, Question, AnswerKey
from app.services.ocr_service import OCRService
from app.services.evaluation_pipeline import EvaluationPipeline

logger = logging.getLogger(__name__)

class KafkaSubmissionConsumer:
    def __init__(self):
        self.consumer = Consumer({
            'bootstrap.servers': settings.KAFKA_BOOTSTRAP_SERVERS,
            'group.id': settings.KAFKA_GROUP_ID,
            'auto.offset.reset': 'earliest'
        })
        self.consumer.subscribe([settings.KAFKA_TOPIC])

    async def start(self):
        logger.info(f"Started Kafka Consumer on topic: {settings.KAFKA_TOPIC}")
        try:
            while True:
                msg = self.consumer.poll(1.0)
                if msg is None:
                    await asyncio.sleep(1)
                    continue
                if msg.error():
                    if msg.error().code() == KafkaError._PARTITION_EOF:
                        continue
                    else:
                        logger.error(f"Kafka error: {msg.error()}")
                        break

                try:
                    payload = json.loads(msg.value().decode('utf-8'))
                    await self.process_message(payload)
                except Exception as e:
                    logger.error(f"Error processing message: {e}")
        finally:
            self.consumer.close()

    async def process_message(self, payload: dict):
        event_type = payload.get("event")
        sub_id = payload.get("submissionId")
        
        if not sub_id:
            return

        db = SessionLocal()
        try:
            if event_type == "SUBMISSION_CREATED":
                doc_url = payload.get("documentUrl")
                logger.info(f"Processing OCR for submission {sub_id}")
                extracted_text = OCRService.extract_text(doc_url)
                
                sub = db.query(Submission).filter(Submission.id == sub_id).first()
                if sub:
                    sub.status = "OCR_DONE"
                    db.commit()
                    
            elif event_type == "EVALUATION_TRIGGERED":
                logger.info(f"Running Evaluation Pipeline for {sub_id}")
                sub = db.query(Submission).filter(Submission.id == sub_id).first()
                if not sub:
                    return
                exam_id = sub.exam_id
                
                questions = db.query(Question).filter(Question.exam_id == exam_id).all()
                total_evals = []
                
                for q in questions:
                    ak = db.query(AnswerKey).filter(AnswerKey.question_id == q.id).first()
                    if not ak:
                        continue
                    
                    student_extracted_answer = "Mock extracted answer for question from document."
                    
                    result = EvaluationPipeline.evaluate_answer(
                        student_text=student_extracted_answer,
                        answer_key=ak.sample_answer,
                        rubric=ak.rubric if ak.rubric else {}
                    )
                    
                    final_score = float(result["score_multiplier"]) * float(q.max_marks)
                    
                    eval_record = Evaluation(
                        submission_id=sub.id,
                        question_id=q.id,
                        score=final_score,
                        feedback=result["feedback"],
                        confidence_score=result["confidence"],
                        layer_scores=result["layers"]
                    )
                    total_evals.append(eval_record)
                
                db.add_all(total_evals)
                
                sub.status = "EVALUATED"
                
                job = db.query(EvaluationJob).filter(EvaluationJob.submission_id == sub_id).first()
                if job:
                    job.status = "COMPLETED"
                    job.completed_at = datetime.utcnow()
                    
                db.commit()
                logger.info(f"Finished evaluation for {sub_id}")
        finally:
            db.close()
