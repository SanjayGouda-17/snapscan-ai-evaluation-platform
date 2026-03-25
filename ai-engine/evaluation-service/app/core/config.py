from pydantic_settings import BaseSettings

class Settings(BaseSettings):
    PROJECT_NAME: str = "SnapScan AI Engine"
    DATABASE_URL: str = "postgresql://root:rootpassword@localhost:5432/snapscan_core"
    KAFKA_BOOTSTRAP_SERVERS: str = "localhost:9092"
    KAFKA_TOPIC: str = "submission_events"
    KAFKA_GROUP_ID: str = "ai-engine-group"
    
    class Config:
        env_file = ".env"

settings = Settings()
