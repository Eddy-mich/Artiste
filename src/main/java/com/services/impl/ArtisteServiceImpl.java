package com.services.impl;

import com.dtos.ArtisteDto;
import com.entities.Artiste;
import com.repositories.ArtisteRepository;
import com.services.ArtisteService;
import com.mappers.ArtisteMapper; // Assurez-vous d'avoir un mapper
import org.springframework.stereotype.Service;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;
import java.util.stream.Collectors;

@Service("artisteService")
public class ArtisteServiceImpl implements ArtisteService {

    private final ArtisteRepository artisteRepository;
    private final ArtisteMapper artisteMapper;

    // Injection par constructeur (recommandé)
    public ArtisteServiceImpl(ArtisteRepository artisteRepository, ArtisteMapper artisteMapper) {
        this.artisteRepository = artisteRepository;
        this.artisteMapper = artisteMapper;
    }
    @Override
    public List<ArtisteDto> listerTousLesArtistes() {
        return artisteRepository.findAll()
                .stream()
                // Remplacez artisteMapper::toDto par la ligne ci-dessous :
                .map(artiste -> artisteMapper.toDto(artiste))
                .collect(Collectors.toList());
    }

    @Override
    public ArtisteDto ajouterArtiste(ArtisteDto artisteDto) {
        Artiste artiste = artisteMapper.toEntity(artisteDto);
        artiste = artisteRepository.save(artiste);
        return artisteMapper.toDto(artiste);
    }

    @Override
    public ArtisteDto trouverParId(Long id) {
        Artiste artiste = artisteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Artiste non trouvé avec l'id : " + id));
        return artisteMapper.toDto(artiste);
    }

    @Override
    public ArtisteDto mettreAJourArtiste(Long id, ArtisteDto artisteDto) {
        if (!artisteRepository.existsById(id)) {
            throw new EntityNotFoundException("Impossible de mettre à jour : Artiste inexistant.");
        }
        Artiste artiste = artisteMapper.toEntity(artisteDto);
        artiste.setId(id); // On force l'ID pour la mise à jour
        return artisteMapper.toDto(artisteRepository.save(artiste));
    }

    @Override
    public void supprimerArtiste(Long id) {
        artisteRepository.deleteById(id);
    }
}