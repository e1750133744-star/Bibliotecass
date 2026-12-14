package com.proyecto.svc_miembros.member.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OrderRequest {

    @NotBlank(message = "El campo orderId (ID del pedido) no puede estar vacío")
    private String orderId;
    @NotBlank(message = "El campo nombre (nombre del miembro) no puede estar vacío")
    private String nombre;
    @NotBlank(message = "El campo memberEmail (correo electrónico del miembro) no puede estar vacío")
    private String memberEmail;
    @NotBlank(message = "El campo membertype (tipo de miembro) no puede estar vacío")
    private String membertype;
    @NotBlank(message = "El campo registrationDate (fecha de registro) no puede estar vacío")
    private String registrationDate;
    @NotBlank(message = "El campo loanactive (préstamo activo) no puede estar vacío")
    private Integer loanactive;
}
