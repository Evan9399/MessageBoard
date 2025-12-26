package com.example.messageboard.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.messageboard.dto.request.MessageRequest;
import com.example.messageboard.dto.response.MessageResponse;
import com.example.messageboard.entity.MessageEntity;
import com.example.messageboard.repository.MessageRepository;

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;

    public MessageResponse addMessage(MessageRequest request) {
        MessageEntity entity = MessageEntity.builder()
                .username(request.getUsername())
                .message(request.getMessage())
                .build();

        MessageEntity saved = messageRepository.save(entity);

        return MessageResponse.builder()
                .username(saved.getUsername())
                .message(saved.getMessage())
                .build();
    }

    public void deleteMessage(Long id) {
        messageRepository.deleteById(id);
    }

    // public void updateMessage(Long id, String message) {
    // messageRepository.updateById(id, message);
    // }

    // public String getMessage(Long id) {
    // return messageRepository.findById(id);
    // }

}
