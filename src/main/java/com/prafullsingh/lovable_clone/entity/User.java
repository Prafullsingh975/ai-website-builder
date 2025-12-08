package com.prafullsingh.lovable_clone.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "users")
//@FieldDefaults(level = AccessLevel.PRIVATE)  //we can remove private if ye are using this will make private
public class User {
    @Id @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String passwordHash;
    private String name;

    private String avatarUrl;

    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    private Instant updatedAt;

    private Instant deletedAt;
}
