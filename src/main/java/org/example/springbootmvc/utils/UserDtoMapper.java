package org.example.springbootmvc.utils;

import org.example.springbootmvc.model.User;
import org.example.springbootmvc.model.dto.UserDto;
import org.springframework.stereotype.Component;

@Component
public class UserDtoMapper {

    private final PetDtoMapper petDtoMapper;

    public UserDtoMapper(PetDtoMapper petDtoMapper) {
        this.petDtoMapper = petDtoMapper;
    }

    public UserDto toUserDto(User user) {
        return new UserDto(
                user.id(),
                user.name(),
                user.email(),
                user.age(),
                user.pets().stream().map(petDtoMapper::toPetDto).toList()
        );
    }

    public User toUser(UserDto userdto) {
        return new User(
                userdto.id(),
                userdto.name(),
                userdto.email(),
                userdto.age(),
                userdto.pets().stream().map(petDtoMapper::toPet).toList()
        );
    }
}
