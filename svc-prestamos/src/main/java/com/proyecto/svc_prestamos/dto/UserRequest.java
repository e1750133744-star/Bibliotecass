package com.proyecto.svc_prestamos.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserRequest {
@NotBlank(message = "El campo isbn no puede estar vacío")
    private String isbn;    
@NotBlank(message = "El campo oldmember no puede estar vacío")
    private String oldmember;
@NotBlank(message = "El campo loansdate no puede estar vacío")
    private String loansdate;
@NotBlank(message = "El campo devolutiondate no puede estar vacío")
    private String devolutiondate;
@NotBlank(message = "El campo realdevolutiondate no puede estar vacío")
    private String realdevolutiondate;
@NotBlank(message = "El campo status no puede estar vacío")
    private String status;    
}
