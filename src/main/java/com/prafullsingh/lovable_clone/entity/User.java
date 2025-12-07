package com.prafullsingh.lovable_clone.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;

@Getter
@Setter
//@FieldDefaults(level = AccessLevel.PRIVATE)  //we can remove private if ye are using this will make private
public class User {
    private Long id;

    private String email;
    private String passwordHash;
    private String name;

    private String avatarUrl;

    private Instant createdAt;

    private Instant updatedAt;

    private Instant deletedAt;
}
