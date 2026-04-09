package com.local.file_upload.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ResponseDto {

    private String customerId;
    private String fileName;
    private long size;
    private UUID docId;
}
