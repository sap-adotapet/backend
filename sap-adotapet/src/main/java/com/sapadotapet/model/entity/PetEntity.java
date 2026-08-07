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
}
