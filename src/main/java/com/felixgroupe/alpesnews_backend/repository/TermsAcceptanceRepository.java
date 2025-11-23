package com.felixgroupe.alpesnews_backend.repository;

import com.felixgroupe.alpesnews_backend.entity.TermsAcceptance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TermsAcceptanceRepository extends JpaRepository<TermsAcceptance, Long> {
    Boolean existsBySessionId(String sessionId);
}
