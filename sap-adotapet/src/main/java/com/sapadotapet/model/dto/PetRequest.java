package com.sapadotapet.model.dto;

import java.util.UUID;

public record PetRequest(
        UUID id,
        String name,
        String breed,
        int age,
        String description
) {}
