package com.local.file_upload.aspect;

import com.local.file_upload.dto.AuditEvent;
import com.local.file_upload.dto.ResponseDto;
import com.local.file_upload.enums.ActionType;
import com.local.file_upload.enums.StatusEnum;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Aspect
@Component
public class AuditAspect {

    @Value("${spring.kafka.topic.audit}")
    private String auditTopic;

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final UserIdentityResolver userIdentityResolver;

    public AuditAspect(KafkaTemplate<String, Object> kafkaTemplate, UserIdentityResolver userIdentityResolver) {
        this.kafkaTemplate = kafkaTemplate;
        this.userIdentityResolver = userIdentityResolver;
    }

    private static final Logger logger = LoggerFactory.getLogger(AuditAspect.class);

    @Around("@annotation(audited)")
    public Object aspectLog(ProceedingJoinPoint proceedingJoinPoint, Audited audited) throws Throwable{

        String user = userIdentityResolver.resolveIdentity();
        AuditEvent auditEvent = new AuditEvent();
        auditEvent.setCustomerId(user);

        try {
            if(audited.action().equals(ActionType.UPLOAD)) {

                auditEvent.setUrl("/local/upload");

                ResponseEntity<?> responseEntity = (ResponseEntity<?>) proceedingJoinPoint.proceed();
                ResponseDto result = (ResponseDto) responseEntity.getBody();
                if (result == null) throw new IllegalStateException("Unable to upload document");
                auditEvent.setDocId(result.getDocId());
                auditEvent.setStatus(StatusEnum.SUCCESS);
                auditEvent.setTimestamp(Instant.now());
                auditEvent.setActionType(ActionType.UPLOAD);
                auditEvent.setEventId(UUID.randomUUID());
                //auditEventRepository.save(auditEvent);
                logResponse(kafkaTemplate.send(auditTopic, auditEvent.getDocId().toString(), auditEvent), auditEvent);
                return new ResponseEntity<>(result, responseEntity.getStatusCode());
            } else {
                auditEvent.setUrl("/local/download");
                auditEvent.setDocId((UUID) proceedingJoinPoint.getArgs()[0]);
                Object result = proceedingJoinPoint.proceed();
                auditEvent.setStatus(StatusEnum.SUCCESS);
                auditEvent.setTimestamp(Instant.now());
                auditEvent.setActionType(ActionType.RETRIEVE);
                auditEvent.setEventId(UUID.randomUUID());
                logResponse(kafkaTemplate.send(auditTopic, auditEvent.getDocId().toString(), auditEvent), auditEvent);
                return result;
            }
        } catch (Exception e) {
            auditEvent.setStatus(StatusEnum.FAILURE);
            auditEvent.setTimestamp(Instant.now());
            auditEvent.setEventId(UUID.randomUUID());
            if (audited.action().equals(ActionType.UPLOAD)) {
                auditEvent.setActionType(ActionType.UPLOAD);
            } else {
                auditEvent.setActionType(ActionType.RETRIEVE);
            }
            logResponse(kafkaTemplate.send(auditTopic, auditEvent), auditEvent);
            throw e;
        }
    }

    private void logResponse(CompletableFuture<SendResult<String, Object>> future, AuditEvent auditEvent) {
        future.whenComplete((response, ex) -> {
            if (ex != null) {
                logger.error("Failed to send audit event to Kafka: eventId={}", auditEvent.getEventId(), ex);
            } else {
                logger.debug("Audit event sent successfully: eventId={}, partition={}, offset={}",
                        auditEvent.getEventId(),
                        response.getRecordMetadata().partition(),
                        response.getRecordMetadata().offset());
            }
        });
    }
}
