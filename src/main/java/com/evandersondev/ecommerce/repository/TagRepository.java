package com.evandersondev.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evandersondev.ecommerce.entities.TagEntity;

public interface TagRepository extends JpaRepository<TagEntity, Long> {
}
