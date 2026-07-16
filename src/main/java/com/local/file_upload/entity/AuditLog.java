package com.local.file_upload.entity;


import com.local.file_upload.enums.ActionType;
import com.local.file_upload.enums.StatusEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "AUDIT_LOG")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private UUID docId;

    private String customerId;

    private String url;

    @Enumerated(EnumType.STRING)
    private StatusEnum status;

    private Instant timestamp;

    @Column(unique = true, nullable = true)
    private UUID eventId;

    @Enumerated(EnumType.STRING)
    private ActionType actionType;
}
