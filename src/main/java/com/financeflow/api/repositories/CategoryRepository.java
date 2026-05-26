package com.financeflow.api.repositories;

import com.financeflow.api.models.Category;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {

    List<Category> findByUserId(UUID userId);
    Category findByIdAndUserId(UUID id, UUID userId);
    @Transactional
    void deleteByIdAndUserId(UUID id, UUID userId);
}
