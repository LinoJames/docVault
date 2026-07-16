package com.local.file_upload.controller;


import com.local.file_upload.aspect.Audited;
import com.local.file_upload.dto.ResponseDto;
import com.local.file_upload.enums.ActionType;
import com.local.file_upload.service.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/local/upload")
public class UploadController {

    @Autowired
    UploadService uploadService;

    @PostMapping
    @Audited(action = ActionType.UPLOAD)
    public ResponseEntity<ResponseDto> uploadFile(@RequestParam MultipartFile file
            , @RequestParam String docType, @RequestParam(required = false) String fileName
                                                  ) {

        ResponseDto responseDto = uploadService.uploadFile(file, docType, fileName);
        return new ResponseEntity<>(responseDto, HttpStatus.OK);
    }
}
