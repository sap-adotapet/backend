package com.sapadotapet.controller;

import com.sapadotapet.model.dto.PetRequest;
import com.sapadotapet.model.entity.PetEntity;
import com.sapadotapet.service.PetService;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("api/pets")
public class PetController {
    private PetService service;

    public PetController(PetService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<PetEntity> createPet(@RequestBody PetRequest request){
        PetEntity response = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<PetEntity> getAllPet(Pageable pageable){
        return service.getAllPets(pageable).getContent();
    }

    @GetMapping("/{id}")
    public Optional<PetEntity> getByIdPet(@PathVariable UUID id){
        return service.getByIdPet(id);
    }

    @DeleteMapping("/{id}")
    public void deleteByIdPet(@PathVariable UUID id){
        service.deleteByIdPet(id);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<PetEntity> patchPet(@PathVariable UUID id, @RequestBody PetRequest request){
        PetEntity response = service.patchPet(id, request);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
