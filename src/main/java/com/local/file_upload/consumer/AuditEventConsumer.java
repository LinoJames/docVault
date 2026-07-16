package com.local.file_upload.consumer;

import com.local.file_upload.Repository.AuditLogRepository;
import com.local.file_upload.aspect.AuditAspect;
import com.local.file_upload.dto.AuditEvent;
import com.local.file_upload.entity.AuditLog;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class AuditEventConsumer {

    private final AuditLogRepository auditLogRepository;

    public AuditEventConsumer(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    private static final Logger logger = LoggerFactory.getLogger(AuditEventConsumer.class);

    @KafkaListener(topics = "${spring.kafka.topic.audit}", groupId = "${spring.kafka.group.id}")
    public void consume(AuditEvent auditEvent) {
        try {
            AuditLog auditLog = new AuditLog();
            auditLog.setEventId(auditEvent.getEventId());
            auditLog.setUrl(auditEvent.getUrl());
            auditLog.setStatus(auditEvent.getStatus());
            auditLog.setTimestamp(auditEvent.getTimestamp());
            auditLog.setDocId(auditEvent.getDocId());
            auditLog.setActionType(auditEvent.getActionType());
            auditLog.setCustomerId(auditEvent.getCustomerId());

            logger.info("ThreadName: {}", Thread.currentThread().getName());
            auditLogRepository.save(auditLog);
        } catch (DataIntegrityViolationException e) {
            logger.warn("Audit already exist in database, skipping.");
        } catch (Exception e) {
            logger.error("Error occurred while saving audit to repository");
            throw e;
        }
    }
}