package com.local.file_upload.service;

import com.local.file_upload.Exception.FileNotFoundException;
import com.local.file_upload.Exception.RequestValidationException;
import com.local.file_upload.Repository.FileUplaodRepository;
import com.local.file_upload.Utils.Utils;
import com.local.file_upload.entity.FileUpload;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class RetrieveService {

    @Autowired
    FileUplaodRepository fileUplaodRepository;

    public ResponseEntity<byte[]> retrieveFile(UUID docId) {

        /*try {
            UUID uuid = UUID.fromString(docId);
        } catch (Exception exception) {
            throw new RequestValidationException("Invalid docId/UUID provided");
        }*/

        FileUpload file = fileUplaodRepository.findById(docId)
                .orElseThrow(() -> new FileNotFoundException("docId does not match any record"));
        String customerId = Utils.getCustomerIdFromContext();

        if (!file.getCustomerId().equals(customerId)) throw new FileNotFoundException("File not found");

        HttpHeaders httpHeaders = new HttpHeaders();
        httpHeaders.setContentType(MediaType.APPLICATION_PDF);
        httpHeaders.setContentDisposition(ContentDisposition.inline()
                .filename(file.getFileName())
                .build());



        return ResponseEntity.ok()
                .headers(httpHeaders)
                .body(file.getByteData());
    }
}
