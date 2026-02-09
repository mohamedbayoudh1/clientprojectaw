package com.example.banking.controllers;

import com.example.banking.entities.Notification;
import com.example.banking.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")  // Allow cross-origin requests from React frontend
@RestController
public class NotificationController {

    @Autowired
    private NotificationRepository notificationRepository;

    // Handle sending a notification
    @MessageMapping("/sendNotification")
    @SendTo("/topic/notifications")
    public Notification send(Notification notification) {
        try {
            System.out.println("Received notification: " + notification);

            // Set the current timestamp
            notification.setTimestamp(new Date());  // Set the timestamp to the current time

            // Save the notification to the database
            notificationRepository.save(notification);
            System.out.println("Notification saved");

            return notification;
        } catch (Exception e) {
            e.printStackTrace();
            return null;  // In case of error, return null
        }
    }

    // Fetch all notifications
    @GetMapping("/notifications")
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }
}
