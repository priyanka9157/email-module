package com.example.mail;

import com.example.mail.ServiceI.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;

@SpringBootTest
class MailApplicationTests {

	@Autowired
	private EmailService emailService;

	@Test
	void contextLoads() {
		System.out.println("Email service");
		emailService.sendEmail("gttvhjgyfyg@gmail.com","test","hello priyanka");
	}

	@Test
	void emailSendWithHtml(){
		System.out.println("Email with html");
		String html =""+
				"<h1 style='color:red;border:1px solid red;'>Learning email service</h1>"+
				"";
		emailService.sendmailWithHtml("gttvhjgyfyg@gmail.com","From Spring Boot",html);
	}

	@Test
	void emailSendWithFile(){
		System.out.println("Email sent with file");
		emailService.sendMiailWithFile("gttvhjgyfyg@gmail.com",
				"From leemin Ho",
				"Hellooooooo",
				new File("/Users/PIKA/OneDrive/Pictures/korean-lee-min-ho-closeup-shot-t1jejgyfj2gzubnx.jpg")
				);
	}

	@Test
	void emailSendWithHtmlFile(){
		System.out.println("Email with html,file");
		String html =""+
				"<h1 style='color:purple;border:1px solid purple;'>Hello</h1>"+
				"";
		emailService.sendMiailWithHtmlFile("gttvhjgyfyg@gmail.com",
				"From leemin Ho",
				html,
				new File("/pikadoc/8dc8a280bfefdcdf76a4301a49fb82eb.jpg")
		);
	}

	@Test
	void emailWithInput(){
		System.out.println("Email with input");
		File file = new File("/pikadoc/1.png");
        try {
            InputStream inputStream = new FileInputStream(file);
			emailService.sendMailWithStream("gttvhjgyfyg@gmail.com",
					"From leemin Ho",
					"Hellooooooo",
					inputStream);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

	}

}
