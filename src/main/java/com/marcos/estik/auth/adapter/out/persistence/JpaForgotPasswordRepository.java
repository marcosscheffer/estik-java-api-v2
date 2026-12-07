package com.marcos.estik.auth.adapter.out.persistence;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaForgotPasswordRepository extends JpaRepository<ForgotPasswordEntity, UUID> {
    
    Optional<ForgotPasswordEntity> findByToken(String token);

}
