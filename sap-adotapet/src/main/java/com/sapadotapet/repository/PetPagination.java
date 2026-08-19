package com.sapadotapet.repository;

import com.sapadotapet.model.entity.PetEntity;
import org.springframework.data.repository.PagingAndSortingRepository;

public interface PetPagination extends PagingAndSortingRepository<PetEntity, Long> {
}
