package org.example.springbootmvc.model.dto;

public record PetDTO(
        Long id,
        String name,
        Long userId
) {
}
