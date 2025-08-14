package com.training.chat_app.model;

import jdk.jfr.DataAmount;

import java.util.Objects;

public class ChatMessage {
    private Long id;
    private String sender;
    private String content;

    //NoArg constructor
    public ChatMessage() {}

    //getters & setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getSender() {
        return sender;
    }
    public void setSender(String sender) {
        this.sender = sender;
    }
    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }
}
