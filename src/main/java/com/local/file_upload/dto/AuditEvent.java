package com.local.file_upload.dto;


import com.local.file_upload.enums.ActionType;
import com.local.file_upload.enums.StatusEnum;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
public class AuditEvent {

    private UUID eventId;

    private UUID docId;

    private String customerId;

    private String url;

    private StatusEnum status;

    private Instant timestamp;

    private ActionType actionType;
}
