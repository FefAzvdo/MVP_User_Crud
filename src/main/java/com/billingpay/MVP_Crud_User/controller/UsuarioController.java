package com.billingpay.MVP_Crud_User.controller;

import com.billingpay.MVP_Crud_User.DTO.request.UsuarioRequestDto;
import com.billingpay.MVP_Crud_User.DTO.response.UsuarioResponseDto;
import com.billingpay.MVP_Crud_User.service.UsuarioService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
@AllArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public Long saveOrUpdateUsuario(@RequestBody UsuarioRequestDto usuarioRequestDto) {
        return usuarioService.saveNewUsuario(usuarioRequestDto);
    }

    @PutMapping
    public void updateUsuario(@RequestBody UsuarioRequestDto usuarioRequestDto) {
        usuarioService.updateUsuario(usuarioRequestDto);
    }

    @GetMapping
    public UsuarioResponseDto findUsuarioById(@RequestParam Long usuarioId) {
        return usuarioService.findUsuarioById(usuarioId);
    }

    @GetMapping("/all")
    public List<UsuarioResponseDto> findAllUsuarios() {
        return usuarioService.findAllUsuarios();
    }

    @DeleteMapping
    public void removeUsuarioById(@RequestParam Long usuarioId) {
        usuarioService.removeUsuarioById(usuarioId);
    }

}
