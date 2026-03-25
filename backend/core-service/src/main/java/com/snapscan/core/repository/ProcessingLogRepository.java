package com.snapscan.core.repository;

import com.snapscan.core.entity.ProcessingLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProcessingLogRepository extends JpaRepository<ProcessingLog, UUID> {
    List<ProcessingLog> findByJobId(UUID jobId);
}
