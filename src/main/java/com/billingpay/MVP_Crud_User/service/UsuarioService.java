package com.billingpay.MVP_Crud_User.service;

import com.billingpay.MVP_Crud_User.DTO.request.UsuarioRequestDto;
import com.billingpay.MVP_Crud_User.DTO.response.UsuarioResponseDto;
import com.billingpay.MVP_Crud_User.component.mapper.UsuarioMapper;
import com.billingpay.MVP_Crud_User.repository.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    private final UsuarioMapper usuarioMapper;

    @Transactional
    public Long saveNewUsuario(UsuarioRequestDto usuarioRequestDto) {
        return usuarioRepository.saveNewUsuario(usuarioMapper.toModel(usuarioRequestDto));
    }

    @Transactional
    public void updateUsuario(UsuarioRequestDto usuarioRequestDto) {
        usuarioRepository.updateUsuario(usuarioMapper.toModel(usuarioRequestDto));
    }

    public UsuarioResponseDto findUsuarioById(Long usuarioId) {
        return usuarioRepository.findUsuarioById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário not found"));
    }

    public List<UsuarioResponseDto> findAllUsuarios() {
        return usuarioRepository.findAllUsuarios();
    }

    public void removeUsuarioById(Long usuarioId) {
        usuarioRepository.removeUsuarioById(usuarioId);
    }

}
