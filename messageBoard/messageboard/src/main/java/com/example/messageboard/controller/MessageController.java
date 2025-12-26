package com.example.messageboard.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.messageboard.dto.request.MessageRequest;
import com.example.messageboard.dto.response.MessageResponse;
import com.example.messageboard.service.MessageService;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/message")
public class MessageController {
    @Autowired
    private MessageService messageService;

    @PostMapping("/add")
    public MessageResponse addMessage(@RequestBody MessageRequest request) {
        return messageService.addMessage(request);
    }
}
