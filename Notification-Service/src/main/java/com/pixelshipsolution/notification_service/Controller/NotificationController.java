package com.pixelshipsolution.notification_service.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notification")
public class NotificationController {

    @Autowired
    private JavaMailSender mailSender; // Inject the mail tool

    @GetMapping("/send-receipt")
    public String sendReceipt(
            @RequestParam String type,
            @RequestParam int quantity,
            @RequestParam double totalCost,
            @RequestParam Long shipId) {

        // 1. Create the Email
        SimpleMailMessage message = new SimpleMailMessage();
        
        // WHO TO SEND TO? (Hardcoded to you for testing)
        message.setTo("amanpall26931@gmail.com");
        
        message.setSubject("🧾 Livestock Receipt - Ship #" + shipId);
        
        String body = "Hello Captain,\n\n" +
                "Loading Confirmed for Ship " + shipId + ".\n" +
                "--------------------------------\n" +
                "Type: " + type + "\n" +
                "Quantity: " + quantity + "\n" +
                "Total Charged: $" + totalCost + "\n" +
                "--------------------------------\n" +
                "Status: PAID\n\n" +
                "Safe Travels!";
        
        message.setText(body);

        // 2. Send It
        try {
            mailSender.send(message);
            System.out.println("✅ REAL EMAIL SENT TO GMAIL!");
            return "Email Sent Successfully";
        } catch (Exception e) {
            System.err.println("❌ Failed to send email: " + e.getMessage());
            return "Error Sending Email";
        }
    }
}