package com.example.mail.ServiceI;

import java.io.File;
import java.io.InputStream;

public interface EmailService {

    //send mail to single person
    void sendEmail(String to,String subject,String message);

    //send mail to multiple person
    void sendMail(String []to,String subject,String message);

    //send email with html
    void sendmailWithHtml(String to,String subject,String htmlContent);

    //send mail with file
    void sendMiailWithFile(String to, String subject, String message, File file);

    //send mail with html,file
    void sendMiailWithHtmlFile(String to, String subject, String htmlContent, File file);

    void sendMiailWithStream(String to, String subject, String message, InputStream inputStream);

}

