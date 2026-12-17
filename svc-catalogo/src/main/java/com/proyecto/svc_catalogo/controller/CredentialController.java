
package com.proyecto.svc_catalogo.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.svc_catalogo.dto.CredentialRequest;
import com.proyecto.svc_catalogo.service.CatalogoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/catalogo")
public class CredentialController {

    private final CatalogoService catalogoService;

    public CredentialController(CatalogoService catalogoService) {
        this.catalogoService = catalogoService;
    }

    // Metodo para registrar un libro
    @PostMapping("/registrar")
    public Map<String, String> registrarLibro(
            @Valid @RequestBody CredentialRequest dto) {

        return catalogoService.registrarLibro(dto);
    }
}
        