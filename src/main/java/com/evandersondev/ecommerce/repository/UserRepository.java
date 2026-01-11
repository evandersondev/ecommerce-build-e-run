package com.evandersondev.ecommerce.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evandersondev.ecommerce.entities.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {
}
