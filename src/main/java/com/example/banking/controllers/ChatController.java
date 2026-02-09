package com.example.banking.controllers;

import com.example.banking.entities.ChatMessage;
import com.example.banking.repository.ChatMessageRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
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
public class ChatController {

    @Autowired
    private ChatMessageRepository chatMessageRepository;

    // Handle sending a chat message
    @Operation(summary = "Send a chat message", description = "Receives and processes a chat message and broadcasts it to all connected clients.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Message sent and saved successfully"),
            @ApiResponse(responseCode = "500", description = "Error processing the message")
    })
    @MessageMapping("/sendMessage")
    @SendTo("/topic/messages")
    public ChatMessage send(ChatMessage message) {
        try {
            System.out.println("Received chat message: " + message);

            // Set the current timestamp
            message.setTimestamp(new Date());  // Set the timestamp to the current time

            // Save the chat message to the database
            chatMessageRepository.save(message);
            System.out.println("Chat message saved");

            return message;
        } catch (Exception e) {
            e.printStackTrace();
            return null;  // In case of error, return null
        }
    }

    // Fetch all chat messages
    @Operation(summary = "Get all chat messages", description = "Fetches all the chat messages stored in the database.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Fetched all chat messages successfully"),
            @ApiResponse(responseCode = "500", description = "Error fetching the messages")
    })
    @GetMapping("/chat/messages")
    public List<ChatMessage> getAllMessages() {
        return chatMessageRepository.findAll();
    }
}
