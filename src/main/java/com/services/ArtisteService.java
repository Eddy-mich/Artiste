package com.services;

import com.dtos.ArtisteDto;
import java.util.List;

/**
 * Interface définissant le contrat métier pour la gestion des artistes.
 * Elle fait le lien entre le Controller (HTTP) et l'implémentation (Logique).
 */
public interface ArtisteService {

    /**
     * Récupère tous les artistes de la base de données.
     * @return Liste de DTO d'artistes.
     */
    List<ArtisteDto> listerTousLesArtistes();

    /**
     * Ajoute un nouvel artiste.
     * @param artisteDto Les données de l'artiste à créer.
     * @return Le DTO de l'artiste créé avec son ID généré.
     */
    ArtisteDto ajouterArtiste(ArtisteDto artisteDto);

    /**
     * Recherche un artiste par son identifiant unique.
     * @param id L'identifiant technique (Long).
     * @return Le DTO de l'artiste trouvé.
     */
    ArtisteDto trouverParId(Long id);

    /**
     * Met à jour un artiste existant.
     * @param id L'ID de l'artiste à modifier.
     * @param artisteDto Les nouvelles données.
     * @return Le DTO mis à jour.
     */
    ArtisteDto mettreAJourArtiste(Long id, ArtisteDto artisteDto);

    /**
     * Supprime définitivement un artiste.
     * @param id L'ID de l'artiste à supprimer.
     */
    void supprimerArtiste(Long id);
}