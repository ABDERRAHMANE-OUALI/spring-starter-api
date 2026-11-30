package com.codewithmosh.store.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Set;


@AllArgsConstructor
@Getter
public class UserDto {
    private String id;
    private String name;
    private String email;
    private UserRole role;

    static public Set<String> fields() {
        return Set.of("id", "name", "email", "role");
    }
}
