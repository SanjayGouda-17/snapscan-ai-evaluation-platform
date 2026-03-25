CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE users ( id UUID DEFAULT uuid_generate_v4() PRIMARY KEY, email VARCHAR(255) UNIQUE NOT NULL, role VARCHAR(50) NOT NULL, hash_pass VARCHAR(255) NOT NULL, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP );
CREATE TABLE institutions ( id UUID DEFAULT uuid_generate_v4() PRIMARY KEY, name VARCHAR(255) NOT NULL, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP );
CREATE TABLE exams ( id UUID DEFAULT uuid_generate_v4() PRIMARY KEY, inst_id UUID REFERENCES institutions(id), name VARCHAR(255) NOT NULL, date TIMESTAMP NOT NULL );
CREATE TABLE questions ( id UUID DEFAULT uuid_generate_v4() PRIMARY KEY, exam_id UUID REFERENCES exams(id), content TEXT NOT NULL, max_marks INT NOT NULL );
CREATE TABLE answer_keys ( id UUID DEFAULT uuid_generate_v4() PRIMARY KEY, question_id UUID REFERENCES questions(id), sample_answer TEXT NOT NULL, rubric JSONB NOT NULL );

CREATE TABLE submissions ( 
    id UUID DEFAULT uuid_generate_v4() PRIMARY KEY, 
    exam_id UUID REFERENCES exams(id), 
    student_id UUID REFERENCES users(id), 
    document_url VARCHAR(512), 
    status VARCHAR(50) NOT NULL
);

CREATE TABLE evaluations (
    id UUID DEFAULT uuid_generate_v4() PRIMARY KEY,
    submission_id UUID REFERENCES submissions(id),
    question_id UUID REFERENCES questions(id),
    score DECIMAL(5,2),
    feedback TEXT,
    confidence_score DECIMAL(5,2),
    layer_scores JSONB
);

CREATE TABLE evaluation_jobs ( id UUID DEFAULT uuid_generate_v4() PRIMARY KEY, submission_id UUID REFERENCES submissions(id), status VARCHAR(50), started_at TIMESTAMP, completed_at TIMESTAMP );
CREATE TABLE processing_logs ( id UUID DEFAULT uuid_generate_v4() PRIMARY KEY, job_id UUID REFERENCES evaluation_jobs(id), step VARCHAR(100), log_message TEXT, created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP );
CREATE TABLE rubric_versions ( id UUID DEFAULT uuid_generate_v4() PRIMARY KEY, answer_key_id UUID REFERENCES answer_keys(id), version INT NOT NULL, rubric_data JSONB NOT NULL, effective_date TIMESTAMP NOT NULL );
CREATE TABLE audit_logs ( id UUID DEFAULT uuid_generate_v4() PRIMARY KEY, entity_name VARCHAR(100), entity_id UUID, action VARCHAR(50), changed_by UUID REFERENCES users(id), changed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP );
