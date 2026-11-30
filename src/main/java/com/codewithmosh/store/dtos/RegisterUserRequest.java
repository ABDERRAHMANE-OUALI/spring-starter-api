package com.codewithmosh.store.dtos;


import com.codewithmosh.store.validations.Lowercase;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterUserRequest(@NotBlank @Size(min = 3) String name,
                                  @NotBlank @Lowercase() @Email String email,
                                  @NotBlank @Size(min = 6, max = 25, message = "password must be between 6 and 25 characters") String password) {
}
