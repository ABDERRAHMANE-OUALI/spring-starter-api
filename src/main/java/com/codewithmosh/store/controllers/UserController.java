package com.codewithmosh.store.controllers;

import com.codewithmosh.store.dtos.UserDto;
import com.codewithmosh.store.mappers.UserMapper;
import com.codewithmosh.store.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class UserController {
    private final UserRepository userRepository;
    private UserMapper userMapper;

    @GetMapping
    public ResponseEntity<List<UserDto>> getUsers(@RequestParam(required = false, defaultValue = "name", name = "sort") String sort) {
        Set<String> sortKeys = UserDto.fields();
        if (!sortKeys.contains(sort)) {
            return ResponseEntity.badRequest().build();
        }
        var sortObj = Sort.by(sort);
        var users = userRepository.findAll(sortObj).stream().map(userMapper::toDto).toList();
        return  ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
        var user = userRepository.findById(id).orElse(null);
        if(user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userMapper.toDto(user));
    }
}
