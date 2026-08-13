package com.sapadotapet.service;

import com.sapadotapet.model.dto.PetRequest;
import com.sapadotapet.model.entity.PetEntity;
import com.sapadotapet.repository.PetJPARepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PetService {
    private PetJPARepository repository;

    public PetService(PetJPARepository repository) {
        this.repository = repository;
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

    public List<PetEntity> getAllPets(){
        return repository.findAll();
    }
}
