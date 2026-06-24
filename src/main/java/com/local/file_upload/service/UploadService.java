package com.local.file_upload.service;

import com.local.file_upload.Exception.FileTransferException;
import com.local.file_upload.Repository.FileUplaodRepository;
import com.local.file_upload.Utils.Utils;
import com.local.file_upload.dto.ResponseDto;
import com.local.file_upload.entity.FileUpload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.Instant;

@Service
@Slf4j
public class UploadService {

    @Autowired
    FileUplaodRepository fileUplaodRepository;

    public ResponseDto uploadFile(MultipartFile file, String doctype, String fileName) {

        String finalFileName = fileName==null
                || fileName.isEmpty() ? file.getOriginalFilename() : fileName;

        String customerId = Utils.getCustomerIdFromContext();

        FileUpload fileUpload = new FileUpload();
        fileUpload.setFileName(finalFileName);
        fileUpload.setTimestamp(Instant.now());
        fileUpload.setDocType(doctype);
        fileUpload.setCustomerId(customerId);
        try {
            fileUpload.setByteData(file.getBytes());
        } catch (IOException e) {
            log.error(e.getMessage());
            throw new FileTransferException("Exception occurred while process file");
        }

        fileUplaodRepository.save(fileUpload);

        return new ResponseDto(customerId, finalFileName, file.getSize(), fileUpload.getUuid());
    }
}
