package org.example.springbootmvc.controller;

import org.example.springbootmvc.model.Pet;
import org.example.springbootmvc.model.dto.PetDTO;
import org.example.springbootmvc.service.PetService;
import org.example.springbootmvc.utils.PetDtoMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/pets")
public class PetController {

    private final PetService petService;

    private final PetDtoMapper petDtoMapper;

    public PetController(PetService petService, PetDtoMapper petDtoMapper) {
        this.petService = petService;
        this.petDtoMapper = petDtoMapper;
    }

    private static Logger log = LoggerFactory.getLogger(UserController.class);

    @PostMapping
    public ResponseEntity<PetDTO> createPet(@RequestBody @Validated PetDTO petDTO) {
        log.info("REST request to create Pet : {}", petDTO);
        var createdPet = petService.createPet(petDtoMapper.toPet(petDTO));
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(petDtoMapper.toPetDto(createdPet));
    }

    @GetMapping("/{petId}")
    public ResponseEntity<PetDTO> getPet(@PathVariable("petId") Long petId) {
        log.debug("REST request to get Pet : {}", petId);
        var pet = petService.getPet(petId);
        return ResponseEntity.ok(petDtoMapper.toPetDto(pet));
    }

    @PutMapping("/{petId}")
    public ResponseEntity<PetDTO> updatePet(
            @PathVariable("petId") Long petId,
            @RequestBody @Validated PetDTO petDTO) {
        log.debug("REST request to update Pet : {}", petId);
        var petToUpdate = new Pet(
                petId,
                petDTO.name(),
                petDTO.userId()
        );
        var updatedPet = petService.updatePet(petToUpdate);
        return ResponseEntity.ok(petDtoMapper.toPetDto(updatedPet));
    }

    @DeleteMapping("/{petId}")
    public ResponseEntity<Void> deletePet(@PathVariable("petId") Long petId) {
        log.debug("REST request to delete Pet : {}", petId);
        petService.deletePet(petId);
        return ResponseEntity.ok().build();
    }
}
