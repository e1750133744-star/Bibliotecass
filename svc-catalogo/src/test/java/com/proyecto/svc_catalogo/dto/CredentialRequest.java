package com.proyecto.svc_catalogo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data

public class CredentialRequest {
    @NotBlank (message = "El campo isbn (código de libro)   no puede estar vacío")
    private String isbn;
    @NotBlank (message = "El campo title (título del libro) no puede estar vacío")
    private String title;
    @NotBlank (message = "El campo author (autor del libro) no puede estar vacío")
    private String author;  
    @NotBlank (message = "El campo genre (género del libro) no puede estar vacío")
    private String genre;
    @NotBlank (message = "El campo yearpublished (año de publicación del libro) no puede estar vacío")
    private Integer yearpublished;
    @NotBlank (message = "El campo disponible (disponibilidad del libro) no puede estar vacío")
    private Boolean disponible;
    @NotBlank (message = "El campo totalcopies (número total de copias del libro) no puede estar vacío")
    private Integer totalcopies;
    @NotBlank (message = "El campo Disponiblecopies (número de copias disponibles del libro) no puede estar vacío")
    private Integer Disponiblecopies;
} 
