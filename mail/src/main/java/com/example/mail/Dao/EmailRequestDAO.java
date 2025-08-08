package com.example.mail.Dao;

import lombok.Data;

@Data
public class EmailRequestDAO {

    private String to;

    private String subject;

    private String message;
}
