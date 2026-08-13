package com.sapadotapet.model.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "pets")
@NoArgsConstructor
@Getter
@Setter
public class PetEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false)
    private UUID id;

    private String name;
    private String breed;
    private int age;

    @Column(length = 1000)
    private String description;

    public PetEntity(UUID id, String name, String breed, int age, String description) {
        this.id = id;
        this.name = name;
        this.breed = breed;
        this.age = age;
        this.description = description;
    }

    public void update(String name, String breed, Integer age, String description) {
        if (name != null) {
            this.name = name;
        }

        if (breed != null) {
            this.breed = breed;
        }

        if (age != null) {
            this.age = age;
        }

        if (description != null) {
            this.description = description;
        }
    }
}
