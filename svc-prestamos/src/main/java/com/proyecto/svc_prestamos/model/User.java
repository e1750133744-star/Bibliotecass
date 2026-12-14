package com.proyecto.svc_prestamos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "users")

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String idUser;
    private String isbn;
    private String oldmember;
    private String loansdate;
    private String devolutiondate;
    private String realdevolutiondate;
    private String status;

}
