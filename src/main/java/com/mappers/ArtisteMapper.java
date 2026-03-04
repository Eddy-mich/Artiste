package com.mappers;

import com.dtos.ArtisteDto;
import com.entities.Artiste;
import org.springframework.stereotype.Component;

@Component
public class ArtisteMapper {
    public static ArtisteDto toDto(Artiste entity) {
        if (entity == null) return null;

        ArtisteDto dto = new ArtisteDto();
        dto.setId(entity.getId());
        dto.setNom(entity.getNom());
        dto.setGenre(entity.getGenre());
        dto.setPays(entity.getPays());
        dto.setDateNaissance(entity.getDateNaissance());
        dto.setBiographie(entity.getBiographie());
        return dto;
    }

    // Transformer un DTO (Entrée API) en Entité (Prêt pour DB)
    public static Artiste toEntity(ArtisteDto dto) {
        if (dto == null) return null;

        Artiste entity = new Artiste();
        entity.setId(dto.getId());
        entity.setNom(dto.getNom());
        entity.setGenre(dto.getGenre());
        entity.setPays(dto.getPays());
        entity.setDateNaissance(dto.getDateNaissance());
        entity.setBiographie(dto.getBiographie());
        return entity;
    }
}
