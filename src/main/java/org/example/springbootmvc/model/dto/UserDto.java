package org.example.springbootmvc.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record UserDto(
        Long id,

        @NotBlank
        String name,

        @Email
        String email,

        @Min(value = 0)
        Integer age,

        @NotNull
        List<PetDTO> pets
) {
}
