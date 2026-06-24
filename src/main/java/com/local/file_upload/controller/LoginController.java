package com.local.file_upload.controller;


import com.local.file_upload.Exception.RequestValidationException;
import com.local.file_upload.Repository.UserRepository;
import com.local.file_upload.entity.User;
import com.local.file_upload.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.local.file_upload.dto.UserDto;

import java.util.Objects;
import java.util.Optional;

@RestController
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder encoder;

    @Autowired
    private JwtUtils jwtUtils;


    @PostMapping
    public ResponseEntity<String> login(@RequestBody UserDto dto) {

        if(dto == null || (dto.getCustomerId() == null || dto.getCustomerId().isEmpty())
                || (dto.getPassword() == null || dto.getPassword().isEmpty())) {
            throw new RequestValidationException("Invalid details provided");
        }

        Optional<User> user = repository.findById(dto.getCustomerId());
        if(user.isEmpty()) throw new RequestValidationException("Invalid details provided");

        if(!encoder.matches(dto.getPassword(), user.get().getHashedPassword())) throw new RequestValidationException("Invalid details provided");

        String token = jwtUtils.generateToken(dto.getCustomerId());

        return new ResponseEntity<>(token,HttpStatus.OK);
    }
}
