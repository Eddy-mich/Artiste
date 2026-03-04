package com.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ArtisteDto {
    private Long id; // généralement généré par la base
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;
    private String genre;
    private String pays;
    private LocalDate dateNaissance;
    private String biographie;
}
