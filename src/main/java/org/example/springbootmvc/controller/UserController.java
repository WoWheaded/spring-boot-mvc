package org.example.springbootmvc.controller;

import org.example.springbootmvc.model.User;
import org.example.springbootmvc.model.dto.UserDto;
import org.example.springbootmvc.service.UserService;
import org.example.springbootmvc.utils.PetDtoMapper;
import org.example.springbootmvc.utils.UserDtoMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController()
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    private final UserDtoMapper userDtoMapper;
    private final PetDtoMapper petDtoMapper;

    private static Logger log = LoggerFactory.getLogger(UserController.class);

    public UserController(UserService userService, UserDtoMapper userDtoMapper, PetDtoMapper petDtoMapper) {
        this.userService = userService;
        this.userDtoMapper = userDtoMapper;
        this.petDtoMapper = petDtoMapper;
    }

    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody @Validated UserDto userDto) {
        log.info("REST request to create User : {}", userDto);
        var createdUser = userService.createUser(userDtoMapper.toUser(userDto));
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(userDtoMapper.toUserDto(createdUser));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getUser(@PathVariable("userId") Long userId) {
        log.debug("REST request to get User : {}", userId);
        var user = userService.getUser(userId);
        return ResponseEntity.ok(userDtoMapper.toUserDto(user));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(
            @PathVariable("userId") Long userId,
            @RequestBody @Validated UserDto userDto) {
        log.debug("REST request to update User : {}", userId);
        var userToUpdate = new User(
                userId,
                userDto.name(),
                userDto.email(),
                userDto.age(),
                userDto.pets().stream().map(petDtoMapper::toPet).toList()
        );
        var updatedUser = userService.updateUser(userToUpdate);
        return ResponseEntity.ok(userDtoMapper.toUserDto(updatedUser));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable("userId") Long userId) {
        log.debug("REST request to delete User : {}", userId);
        userService.deleteUser(userId);
        return ResponseEntity.ok().build();
    }
}
