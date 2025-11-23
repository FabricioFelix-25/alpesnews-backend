package com.felixgroupe.alpesnews_backend.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "terms_acceptances")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TermsAcceptance {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sessionId;

    private String ipAddress;

    private String termsVersion = "1.0";

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime acceptedAt;
}
