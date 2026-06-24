package com.local.file_upload.Repository;

import com.local.file_upload.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {
}
