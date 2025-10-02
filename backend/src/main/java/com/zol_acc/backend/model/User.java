package com.zol_acc.backend.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;
import java.util.UUID;


@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @Column(columnDefinition = "uuid")
    private UUID id;


    @Column(unique = true, nullable = false)
    private String email;


    @Column(nullable = false)
    private String passwordHash;


    private String firstName;
    private String lastName;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;


    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;


    @PrePersist
    void onCreate() {
        this.id = UUID.randomUUID();
        this.createdAt = OffsetDateTime.now();
        this.updatedAt = this.createdAt;
    }


    @PreUpdate
    void onUpdate() {
        this.updatedAt = OffsetDateTime.now();
    }
}