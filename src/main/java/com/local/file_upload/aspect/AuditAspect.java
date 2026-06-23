package com.local.file_upload.aspect;

import com.local.file_upload.Repository.AuditLogRepository;
import com.local.file_upload.dto.ResponseDto;
import com.local.file_upload.entity.AuditLog;
import com.local.file_upload.enums.StatusEnum;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Aspect
@Component
public class AuditAspect {

    private final UserIdentityResolver userIdentityResolver;
    private final AuditLogRepository auditLogRepository;

    public AuditAspect(UserIdentityResolver userIdentityResolver, AuditLogRepository auditLogRepository) {
        this.userIdentityResolver = userIdentityResolver;
        this.auditLogRepository = auditLogRepository;
    }

    @Around("@annotation(audited)")
    public Object aspectLog(ProceedingJoinPoint proceedingJoinPoint, Audited audited) throws Throwable{

        String user = userIdentityResolver.resolveIdentity();
        AuditLog auditLog = new AuditLog();
        auditLog.setCustomerId(user);

        try {
            if(audited.action().equalsIgnoreCase("UPLOAD")) {
                auditLog.setUrl("/local/upload");

                ResponseEntity<?> responseEntity = (ResponseEntity<?>) proceedingJoinPoint.proceed();
                ResponseDto result = (ResponseDto) responseEntity.getBody();
                assert result != null;
                auditLog.setDocId(result.getDocId());
                auditLog.setStatus(StatusEnum.SUCCESS);
                auditLog.setTimestamp(Instant.now());
                auditLogRepository.save(auditLog);
                return new ResponseEntity<>(result, HttpStatus.OK);
            } else {
                auditLog.setUrl("/local/download");
                auditLog.setDocId((UUID) proceedingJoinPoint.getArgs()[0]);
                Object result = proceedingJoinPoint.proceed();
                auditLog.setStatus(StatusEnum.SUCCESS);
                auditLog.setTimestamp(Instant.now());
                auditLogRepository.save(auditLog);
                return result;
            }
        } catch (Exception e) {
            auditLog.setStatus(StatusEnum.FAILURE);
            auditLog.setTimestamp(Instant.now());
            auditLogRepository.save(auditLog);
            throw e;
        }
    }
}
