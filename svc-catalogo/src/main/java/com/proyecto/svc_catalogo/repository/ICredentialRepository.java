package com.proyecto.svc_catalogo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.svc_catalogo.model.Credential;

public interface ICredentialRepository  extends JpaRepository<Credential, String> {
    Optional<Credential> findByUsername(String username);
}
