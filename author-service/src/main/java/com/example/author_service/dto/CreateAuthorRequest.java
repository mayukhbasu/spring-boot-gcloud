package com.example.author_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

public class CreateAuthorRequest {
    @Setter
    @Getter
    @NotNull(message = "Name should not be null")
    private String name;
    @Setter
    @Getter
    @NotNull(message = "Email should not be null")
    @Email
    private String email;

}
