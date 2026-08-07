package com.sapadotapet.repository;

import com.sapadotapet.model.entity.PetEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PetJPARepository extends JpaRepository<PetEntity, UUID> {
    PetEntity save(PetEntity entity);
}
