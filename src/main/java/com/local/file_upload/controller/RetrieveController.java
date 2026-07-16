package com.local.file_upload.controller;


import com.local.file_upload.aspect.Audited;
import com.local.file_upload.enums.ActionType;
import com.local.file_upload.service.RetrieveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/local/download")
public class RetrieveController {

    @Autowired
    RetrieveService retrieveService;

    @GetMapping
    @Audited(action = ActionType.RETRIEVE)
    public ResponseEntity<byte[]> retrieveFile(@RequestParam UUID docId) {

        return retrieveService.retrieveFile(docId);
    }
}
