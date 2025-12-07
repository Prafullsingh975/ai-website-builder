package com.prafullsingh.lovable_clone.entity;

import com.prafullsingh.lovable_clone.enums.MessageRole;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChatMessage {
    Long id;
    ChatSession chatSession;

    String content;
    String toolCall; //JSON array of tool called

    Integer tokenUsed;

    Instant createdAt;
    MessageRole role;
}
