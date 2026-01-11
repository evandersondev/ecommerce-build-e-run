package com.evandersondev.ecommerce.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.evandersondev.ecommerce.controller.dto.CreateUserDto;
import com.evandersondev.ecommerce.entities.BillingAddressEntity;
import com.evandersondev.ecommerce.entities.UserEntity;
import com.evandersondev.ecommerce.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserEntity createUser(CreateUserDto dto) {
        var billingAddress = new BillingAddressEntity();
        billingAddress.setAddress(dto.address());
        billingAddress.setNumber(dto.number());
        billingAddress.setComplement(dto.complement());

        var user = new UserEntity();
        user.setName(dto.fullName());
        user.setBillingAddress(billingAddress);

        return this.userRepository.save(user);
    }

    public Optional<UserEntity> findById(UUID userId) {
        return this.userRepository.findById(userId);
    }

    public boolean deleteById(UUID userId) {
        var user = this.userRepository.findById(userId);

        if (user.isPresent()) {
            this.userRepository.deleteById(userId);
        }

        return user.isPresent();
    }

}
