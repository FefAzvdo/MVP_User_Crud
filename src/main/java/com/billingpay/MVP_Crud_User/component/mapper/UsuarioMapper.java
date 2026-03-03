package com.billingpay.MVP_Crud_User.component.mapper;

import com.billingpay.MVP_Crud_User.DTO.request.UsuarioRequestDto;
import com.billingpay.MVP_Crud_User.DTO.response.UsuarioResponseDto;
import com.billingpay.MVP_Crud_User.model.Usuario;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public final class UsuarioMapper {

    public Usuario toModel(UsuarioRequestDto requestDto) {
        Objects.requireNonNull(requestDto, "requestDto must not be null");

        final Long usuarioId = requestDto.getUsuarioId();
        final String name = Objects.requireNonNull(requestDto.getName(), "requestDto.name must not be null");

        return new Usuario(usuarioId, name);
    }

    public UsuarioResponseDto toUsuarioResponse(Usuario usuario) {
        Objects.requireNonNull(usuario, "usuario must not be null");

        return UsuarioResponseDto.builder()
                .usuarioId(usuario.getUsuarioId())
                .name(usuario.getName())
                .build();
    }
}