package com.local.file_upload.Repository;

import com.local.file_upload.entity.FileUpload;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface FileUplaodRepository extends JpaRepository<FileUpload, UUID> {

}
