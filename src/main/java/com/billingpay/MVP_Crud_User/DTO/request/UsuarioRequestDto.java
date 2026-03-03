package com.billingpay.MVP_Crud_User.DTO.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioRequestDto {

    private Long usuarioId;

    @NonNull
    private String name;

}
