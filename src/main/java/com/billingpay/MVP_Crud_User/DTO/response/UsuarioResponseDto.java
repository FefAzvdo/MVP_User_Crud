package com.billingpay.MVP_Crud_User.DTO.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioResponseDto {

    private Long usuarioId;

    private String name;

}
