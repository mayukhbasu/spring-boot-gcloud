package com.example.author_service.dto;

import lombok.Getter;
import lombok.Setter;

public class AuthorResponse {
    @Getter
    @Setter
    private String name;
    @Getter
    @Setter
    private String email;
}
