from sqlalchemy import Column, String, Integer, Numeric, ForeignKey, DateTime, JSON
from sqlalchemy.dialects.postgresql import UUID
import uuid
from datetime import datetime
from app.core.database import Base

class Submission(Base):
    __tablename__ = "submissions"
    id = Column(UUID(as_uuid=True), primary_key=True, default=uuid.uuid4)
    exam_id = Column(UUID(as_uuid=True))
    student_id = Column(UUID(as_uuid=True))
    document_url = Column(String)
    status = Column(String)

class Question(Base):
    __tablename__ = "questions"
    id = Column(UUID(as_uuid=True), primary_key=True, default=uuid.uuid4)
    exam_id = Column(UUID(as_uuid=True))
    content = Column(String)
    max_marks = Column(Integer)

class AnswerKey(Base):
    __tablename__ = "answer_keys"
    id = Column(UUID(as_uuid=True), primary_key=True, default=uuid.uuid4)
    question_id = Column(UUID(as_uuid=True), ForeignKey("questions.id"))
    sample_answer = Column(String)
    rubric = Column(JSON)

class Evaluation(Base):
    __tablename__ = "evaluations"
    id = Column(UUID(as_uuid=True), primary_key=True, default=uuid.uuid4)
    submission_id = Column(UUID(as_uuid=True), ForeignKey("submissions.id"))
    question_id = Column(UUID(as_uuid=True), ForeignKey("questions.id"))
    score = Column(Numeric(5, 2))
    feedback = Column(String)
    confidence_score = Column(Numeric(5, 2))
    layer_scores = Column(JSON)

class EvaluationJob(Base):
    __tablename__ = "evaluation_jobs"
    id = Column(UUID(as_uuid=True), primary_key=True, default=uuid.uuid4)
    submission_id = Column(UUID(as_uuid=True), ForeignKey("submissions.id"))
    status = Column(String)
    started_at = Column(DateTime)
    completed_at = Column(DateTime)
