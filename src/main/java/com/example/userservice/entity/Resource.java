package com.example.userservice.entity;

public package com.example.userservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "resources")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Resource {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String subject;
    private String filePath;

    @ManyToOne
    @JoinColumn(name = "uploader_id", nullable = false)
    private User uploader;
}
 Resource {
    
}
