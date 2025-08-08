package com.example.mail.Controller;


import com.example.mail.Dao.CustomResponse;
import com.example.mail.Dao.EmailRequestDAO;
import com.example.mail.ServiceI.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping(value = "api/email")
public class EmailController {

    private EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @PostMapping("/send")
    public ResponseEntity<?> sendEmail(@RequestBody EmailRequestDAO emailRequestDAO){

        emailService.sendmailWithHtml(emailRequestDAO.getTo(),emailRequestDAO.getSubject(),emailRequestDAO.getMessage());
        return ResponseEntity.ok(CustomResponse.builder().message("Success").httpStatus(HttpStatus.OK).status(true).build()
        );
    }

    @PostMapping("/sendwithfile")
    public ResponseEntity<?>sendEmailWithFile(@RequestPart EmailRequestDAO emailRequestDAO, @RequestPart MultipartFile file) {
        try {
            emailService.sendMailWithStream(emailRequestDAO.getTo(),emailRequestDAO.getSubject(),emailRequestDAO.getMessage(),file.getInputStream());
            return ResponseEntity.ok(CustomResponse.builder().message("Success").httpStatus(HttpStatus.OK).status(true).build()
            );
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
