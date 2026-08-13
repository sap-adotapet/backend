package com.sapadotapet.model.dto;

import java.util.UUID;

public record PetRequest(
        UUID id,
        String name,
        String breed,
        Integer age,
        String description
) {}
