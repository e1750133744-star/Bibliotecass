package com.proyecto.svc_catalogo.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "credentials")

public class Credential {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)

private String isbn;
@Column(name = "title", nullable = false)
private String title;
@Column(name = "author")
private String author;
@Column(name = "genre")
private String genre;
@Column(name = "year_published")
private Integer yearpublished;
@Column(name = "disponible")
private Boolean disponible;
@Column(name = "total_copies")
private Integer totalcopies;
@Column(name = "disponible_copies")
private Integer Disponiblecopies;

}
