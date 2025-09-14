package com.example.userservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "profiles")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Profile {
    @Id
    private Long userId;

    private String fullName;
    private String bio;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;
}
