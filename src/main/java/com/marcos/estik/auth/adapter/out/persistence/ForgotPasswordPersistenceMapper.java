package com.marcos.estik.auth.adapter.out.persistence;

import org.mapstruct.Mapper;

import com.marcos.estik.auth.domain.ForgotPassword;

@Mapper(componentModel = "spring")
public interface ForgotPasswordPersistenceMapper {

    ForgotPasswordEntity toEntity(ForgotPassword forgotPassword);

    ForgotPassword toDomain(ForgotPasswordEntity forgotPasswordEntity);
    
}
