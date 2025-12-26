package com.example.messageboard.dto.request;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MessageRequest {
    private String username;
    private String message;

}
