package com.sapadotapet.service;

import com.sapadotapet.exception.authentication.PetNotFoundException;
import com.sapadotapet.model.dto.PetRequest;
import com.sapadotapet.model.entity.PetEntity;
import com.sapadotapet.repository.PetJPARepository;
import com.sapadotapet.repository.PetPagination;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PetService {
    private PetJPARepository repository;
    private PetPagination pagination;

    public PetService(PetJPARepository repository, PetPagination pagination) {
        this.repository = repository;
        this.pagination = pagination;
    }

    public PetEntity create(PetRequest request){

        PetEntity entity = new PetEntity();

        entity.setName(request.name());
        entity.setBreed(request.breed());
        entity.setAge(request.age());
        entity.setDescription(request.description());

        PetEntity savedEntity = repository.save(entity);

        return savedEntity;
    }

    public Page<PetEntity> getAllPets(Pageable pageable){
        return pagination.findAll(pageable);
    }

    public Optional<PetEntity> getByIdPet(UUID id){
        return Optional.of(repository.findById(id)
                .orElseThrow(() -> new PetNotFoundException("Pet not found with id: " + id)));
    }

    public PetEntity patchPet(UUID id, PetRequest request){

        PetEntity entity = repository.findById(id)
                .orElseThrow(() -> new PetNotFoundException("Pet not found with id: " + id));

        entity.update(
                request.name(),
                request.breed(),
                request.age(),
                request.description()
        );

        return repository.save(entity);
    }

    public void deleteByIdPet(UUID id){
        repository.deleteById(id);
    }
}
