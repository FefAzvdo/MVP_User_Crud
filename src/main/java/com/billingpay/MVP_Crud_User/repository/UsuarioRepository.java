package com.billingpay.MVP_Crud_User.repository;

import com.billingpay.MVP_Crud_User.DTO.response.UsuarioResponseDto;
import com.billingpay.MVP_Crud_User.model.Usuario;
import org.jdbi.v3.sqlobject.config.RegisterBeanMapper;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository {

    @SqlUpdate("INSERT INTO usuario (name) VALUES (:name)")
    @GetGeneratedKeys("usuarioid")
    Long saveNewUsuario(@BindBean Usuario usuario);

    @SqlQuery("SELECT * FROM usuario WHERE usuarioid = :usuarioId")
    @RegisterBeanMapper(UsuarioResponseDto.class)
    Optional<UsuarioResponseDto> findUsuarioById(@Bind("usuarioId") Long usuarioId);

    @SqlQuery("SELECT * FROM usuario")
    @RegisterBeanMapper(UsuarioResponseDto.class)
    List<UsuarioResponseDto> findAllUsuarios();

    @SqlUpdate("UPDATE usuario SET name = :name WHERE usuarioid = :usuarioId")
    void updateUsuario(@BindBean Usuario usuario);

    @SqlUpdate("DELETE FROM usuario WHERE usuarioid = :usuarioId")
    void removeUsuarioById(@Bind("usuarioId") Long usuarioId);
}