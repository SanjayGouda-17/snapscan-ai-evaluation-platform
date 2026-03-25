package com.snapscan.core.event;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
@Slf4j
public class SubmissionEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private static final String TOPIC = "submission_events";

    public void publishSubmissionCreated(UUID submissionId, String documentUrl) {
        String payload = String.format("{\"submissionId\":\"%s\", \"documentUrl\":\"%s\", \"event\":\"SUBMISSION_CREATED\"}", submissionId, documentUrl);
        log.info("Publishing Kafka event for new submission: {}", submissionId);
        kafkaTemplate.send(TOPIC, submissionId.toString(), payload);
    }

    public void publishEvaluationTriggered(UUID submissionId) {
        String payload = String.format("{\"submissionId\":\"%s\", \"event\":\"EVALUATION_TRIGGERED\"}", submissionId);
        log.info("Publishing Kafka event to trigger evaluation for: {}", submissionId);
        kafkaTemplate.send(TOPIC, submissionId.toString(), payload);
    }
}
