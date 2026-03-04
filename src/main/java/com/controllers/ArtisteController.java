package com.controllers;

import com.dtos.ArtisteDto;
import com.services.ArtisteService; // Injection de l'interface
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/artistes")
public class ArtisteController {

    // On utilise l'interface pour plus de flexibilité
    private final ArtisteService artisteService;

    public ArtisteController(ArtisteService artisteService) {
        this.artisteService = artisteService;
    }

    /**
     * Obtenir tous les artistes
     */
    @GetMapping
    public List<ArtisteDto> getArtistes() {
        // Appelle la méthode listerTousLesArtistes() du Service
        return artisteService.listerTousLesArtistes();
    }

    /**
     * Obtenir un artiste grâce à son Id
     */
    @GetMapping("/{id}")
    public ArtisteDto getArtiste(@PathVariable Long id) {
        // Appelle la méthode trouverParId(id) du Service
        return artisteService.trouverParId(id);
    }

    /**
     * Création d'un nouvel artiste
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ArtisteDto saveArtiste(@RequestBody ArtisteDto artisteDto) {
        // Appelle la méthode ajouterArtiste(dto) du Service
        return artisteService.ajouterArtiste(artisteDto);
    }

    /**
     * Mettre à jour un artiste
     */
    @PutMapping("/{id}")
    public ArtisteDto updateArtiste(@PathVariable Long id, @RequestBody ArtisteDto artisteDto) {
        // Appelle la méthode mettreAJourArtiste(id, dto) du Service
        return artisteService.mettreAJourArtiste(id, artisteDto);
    }

    /**
     * Supprimer un artiste
     */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteArtiste(@PathVariable Long id) {
        // Appelle la méthode supprimerArtiste(id) du Service
        artisteService.supprimerArtiste(id);
    }
}