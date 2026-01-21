package com.controllers;

import com.entities.ChatMessage;
import com.services.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import java.security.Principal; // Import standard Java Security

@Controller
public class ChatController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private ChatService chatService;

    @MessageMapping("/chat")
    public void processMessage(@Payload ChatMessage message, Principal principal) {
        String senderId = principal.getName();

        // Verificare Admin
        var auth = (org.springframework.security.core.Authentication) principal;
        boolean isAdmin = auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        System.out.println("SECURE CHAT -> Sender: " + senderId + " | Role Admin? " + isAdmin);

        message.setSenderId(senderId);
        message.setAdmin(isAdmin);

        // CAZ 1: Admin răspunde unui client
        if (isAdmin && message.getRecipientId() != null) {
            System.out.println("ROUTING: Admin -> Client " + message.getRecipientId());

            // 1. Trimitem la Client (Destinatarul)
            messagingTemplate.convertAndSend("/queue/messages/" + message.getRecipientId(), message);

            // 2. <--- FIX: Trimitem și la Admini (ca să îți vezi propriul mesaj în chat)
            messagingTemplate.convertAndSend("/topic/admin", message);
        }

        // CAZ 2: Client trimite mesaj
        else {
            System.out.println("ROUTING: Client -> Admins");
            messagingTemplate.convertAndSend("/topic/admin", message);
            messagingTemplate.convertAndSend("/queue/messages/" + senderId, message);

            // Chatbot Logic...
            String botResponse = chatService.generateResponse(message.getContent());
            if (botResponse != null) {
                try { Thread.sleep(300); } catch (InterruptedException e) {}
                ChatMessage responseMsg = new ChatMessage("System", senderId, botResponse, true);
                messagingTemplate.convertAndSend("/queue/messages/" + senderId, responseMsg);
            }
        }
    }
}