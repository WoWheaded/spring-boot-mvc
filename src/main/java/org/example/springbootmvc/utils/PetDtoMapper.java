package org.example.springbootmvc.utils;

import org.example.springbootmvc.model.Pet;
import org.example.springbootmvc.model.dto.PetDTO;
import org.springframework.stereotype.Component;

@Component
public class PetDtoMapper {

    public PetDTO toPetDto(Pet createdPet) {
        return new PetDTO(
                createdPet.id(),
                createdPet.name(),
                createdPet.userId()
        );
    }

    public Pet toPet(PetDTO createdPetDTO) {
        return new Pet(
                createdPetDTO.id(),
                createdPetDTO.name(),
                createdPetDTO.userId()
        );
    }
}
