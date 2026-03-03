package com.billingpay.MVP_Crud_User.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.jdbi.v3.core.mapper.reflect.JdbiConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor(onConstructor = @__({@JdbiConstructor}))
public class Usuario {

    private Long usuarioId;

    @NonNull
    private String name;
}