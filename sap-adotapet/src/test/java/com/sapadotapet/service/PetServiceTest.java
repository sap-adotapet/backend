package com.sapadotapet.service;

import com.sapadotapet.model.dto.PetRequest;
import com.sapadotapet.model.entity.PetEntity;
import com.sapadotapet.repository.PetJPARepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PetServiceTest {

    @Mock
    private PetJPARepository repository;

    @InjectMocks
    private PetService service;


    @Test
    void create() {
        PetRequest request = new PetRequest(
            null,
            "Pit",
            "Golden",
             1,
            "Anim deserunt cillum duo tempor laborum exercitation placerat. Reprehenderit vel nam."
        );

        PetEntity entity = new PetEntity(
                UUID.randomUUID(),
                request.name(),
                request.breed(),
                request.age(),
                request.description()
        );

        when(repository.save(any(PetEntity.class))).thenReturn(entity);

        PetEntity result = service.create(request);

        assertEquals(entity.getId(), result.getId());
        assertEquals(entity.getName(), result.getName());
        assertEquals(entity.getBreed(), result.getBreed());
        assertEquals(entity.getAge(), result.getAge());
        assertEquals(entity.getDescription(), result.getDescription());

        verify(repository).save(any(PetEntity.class));
    }
    
    @Test
    void getByIdPet() {
        UUID id = UUID.randomUUID();

        PetEntity entity = new PetEntity(
                id,
                "Pit",
                "Golden",
                1,
                "Anim deserunt cillum duo tempor laborum exercitation placerat. Reprehenderit vel nam."
        );

        Optional<PetEntity> expected = Optional.of(entity);

        when(repository.findById(id)).thenReturn(expected);

        Optional<PetEntity> result = service.getByIdPet(id);

        assertEquals(expected, result);

        verify(repository).findById(id);
    }

    @Test
    void patchPet() {
        UUID id = UUID.randomUUID();

        PetEntity entity = new PetEntity(
                id,
                "Pit",
                "Golden",
                1,
                "Old description"
        );

        PetRequest request = new PetRequest(
                null,
                "Rose",
                "Labrador",
                2,
                "Lorem"
        );

        when(repository.findById(id)).thenReturn(Optional.of(entity));
        when(repository.save(any(PetEntity.class))).thenReturn(entity);

        PetEntity result = service.patchPet(id, request);

        assertEquals(id, result.getId());
        assertEquals("Rose", result.getName());
        assertEquals("Labrador", result.getBreed());
        assertEquals(2, result.getAge());
        assertEquals("Lorem", result.getDescription());

        verify(repository).findById(id);
        verify(repository).save(entity);
    }

    @Test
    void deleteByIdPet() {
        UUID id = UUID.randomUUID();

        service.deleteByIdPet(id);

        verify(repository).deleteById(id);
    }
}