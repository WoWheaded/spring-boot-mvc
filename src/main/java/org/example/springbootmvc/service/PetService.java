package org.example.springbootmvc.service;

import org.example.springbootmvc.model.Pet;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PetService {

    private final UserService userService;

    private final AtomicLong idCounter;

    public PetService(UserService userService) {
        this.userService = userService;
        this.idCounter = new AtomicLong();
    }

    public Pet createPet(Pet pet) {
        if (pet.id() != null) {
            throw new IllegalArgumentException("Pet with id " + pet.id() + " already exists");
        }
        var petToSave = new Pet(
                idCounter.incrementAndGet(),
                pet.name(),
                pet.userId());
        userService.getUser(pet.userId()).pets().add(petToSave);
        return petToSave;
    }

    public Pet getPet(Long petId) {
        return findPetById(petId)
                .orElseThrow(() -> new NoSuchElementException("Pet with id " + petId + " does not exist"));
    }

    public Pet updatePet(Pet pet) {
        if (pet.id() == null) {
            throw new IllegalArgumentException("Pet id does not exist");
        }

        var foundedPet = findPetById(pet.id())
                .orElseThrow(() -> new NoSuchElementException("Pet with id " + pet.id() + " does not exist"));
        var updatedPet = new Pet(
                foundedPet.id(),
                pet.name(),
                foundedPet.userId()
        );
        var user = userService.getUser(pet.userId());
        user.pets().remove(foundedPet);
        user.pets().add(updatedPet);
        return updatedPet;
    }

    public void deletePet(Long petId) {
        var petToDelete = findPetById(petId)
                .orElseThrow(() -> new NoSuchElementException("Pet with id " + petId + " does not exist"));
        var user = userService.getUser(petToDelete.userId());
        user.pets().remove(petToDelete);
    }

    private Optional<Pet> findPetById(Long petId) {
        return userService.getAllUsers()
                .stream()
                .flatMap(user -> user.pets().stream())
                .filter(pet -> pet.id().equals(petId))
                .findFirst();
    }
}
