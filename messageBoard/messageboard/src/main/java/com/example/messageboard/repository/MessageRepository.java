package com.example.messageboard.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.messageboard.entity.MessageEntity;

public interface MessageRepository extends JpaRepository<MessageEntity, Long> {

}
