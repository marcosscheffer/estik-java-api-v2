package com.marcos.estik.auth.adapter.out.persistence;

import org.springframework.stereotype.Component;

import com.marcos.estik.auth.application.port.out.ForgotPasswordRepositoryPort;
import com.marcos.estik.auth.domain.ForgotPassword;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ForgotPasswordRepository implements ForgotPasswordRepositoryPort{

    private final JpaForgotPasswordRepository jpaForgotPasswordRepository;
    private final ForgotPasswordPersistenceMapper forgotPasswordPersistenceMapper;

    @Override
    public ForgotPassword findByToken(String token) {
        return forgotPasswordPersistenceMapper.toDomain(
            jpaForgotPasswordRepository.findByToken(token).orElseThrow(EntityNotFoundException::new)
        );
    }

    @Override
    public ForgotPassword save(ForgotPassword forgotPassword) {
        ForgotPasswordEntity forgotPasswordEntity = forgotPasswordPersistenceMapper.toEntity(forgotPassword);
        ForgotPasswordEntity forgotPasswordEntitySaved = jpaForgotPasswordRepository.save(forgotPasswordEntity);
        return forgotPasswordPersistenceMapper.toDomain(forgotPasswordEntitySaved);
    }
}
