package com.example.userservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "reputation")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Reputation {
    @Id
    private Long userId;

    private int points;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;
}
