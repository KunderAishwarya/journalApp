package net.engineeringdigest.journalApp.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTest {

    @Autowired
    private EmailService emailService;

    @Test
    public void testsendMail(){
        emailService.sendEmail("aishwarya.kunder26@gmail.com",
                "Testing java mail sender",
                "Hi, aap kaise hai?");
    }
}
