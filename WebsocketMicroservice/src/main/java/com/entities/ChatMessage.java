package com.entities;

public class ChatMessage {
    private String senderId;    // ID-ul celui care trimite (Client sau Admin)
    private String recipientId; // ID-ul destinatarului ("admin" sau ID-ul Clientului)
    private String senderName;  // Numele afișat (ex: "Ion Popescu" sau "Support Team")
    private String content;     // Mesajul propriu-zis
    private boolean isAdmin;    // Flag pentru a colora diferit mesajele în UI

    public ChatMessage() {}

    public ChatMessage(String senderId, String recipientId, String content, boolean isAdmin) {
        this.senderId = senderId;
        this.recipientId = recipientId;
        this.content = content;
        this.isAdmin = isAdmin;
    }

    // Getters & Setters standard
    public String getSenderId() { return senderId; }
    public void setSenderId(String senderId) { this.senderId = senderId; }
    public String getRecipientId() { return recipientId; }
    public void setRecipientId(String recipientId) { this.recipientId = recipientId; }
    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public boolean isAdmin() { return isAdmin; }
    public void setAdmin(boolean admin) { isAdmin = admin; }
}