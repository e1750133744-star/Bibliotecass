
package com.proyecto.svc_catalogo.service;

import java.util.Map;

import org.springframework.stereotype.Service;

import com.proyecto.svc_catalogo.dto.CredentialRequest;
import com.proyecto.svc_catalogo.model.Credential;
import com.proyecto.svc_catalogo.repository.ICredentialRepository;

@Service
public class CatalogoService {

    private final ICredentialRepository credentialRepository;

    public CatalogoService(ICredentialRepository credentialRepository) {
        this.credentialRepository = credentialRepository;
    }

    // Metodo para registrar un libro
    public Map<String, String> registrarLibro(CredentialRequest dto) {

        Credential credential = new Credential();

        credential.setIsbn(dto.getIsbn());
        credential.setTitle(dto.getTitle());
        credential.setAuthor(dto.getAuthor());
        credential.setGenre(dto.getGenre());
        credential.setYearpublished(dto.getYearpublished());
        credential.setDisponible(dto.getDisponible());
        credential.setTotalcopies(dto.getTotalcopies());
        credential.setDisponiblecopies(dto.getDisponiblecopies());

        credentialRepository.save(credential);

        return Map.of(
                "mensaje", "Libro registrado correctamente"
        );
    }
}
