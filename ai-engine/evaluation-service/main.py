from fastapi import FastAPI
import asyncio
from app.consumers.kafka_consumer import KafkaSubmissionConsumer
import logging

logging.basicConfig(level=logging.INFO)

app = FastAPI(title="SnapScan AI Engine")

kafka_consumer = KafkaSubmissionConsumer()

@app.on_event("startup")
async def startup_event():
    asyncio.create_task(kafka_consumer.start())

@app.get("/health")
def health_check():
    return {"status": "ok", "service": "AI Engine"}
