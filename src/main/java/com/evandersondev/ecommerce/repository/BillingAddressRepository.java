package com.evandersondev.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.evandersondev.ecommerce.entities.BillingAddressEntity;

public interface BillingAddressRepository extends JpaRepository<BillingAddressEntity, Long> {
}
