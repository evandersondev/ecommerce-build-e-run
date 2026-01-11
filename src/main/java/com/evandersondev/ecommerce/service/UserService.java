package com.evandersondev.ecommerce.service;

import org.springframework.stereotype.Service;

import com.evandersondev.ecommerce.controller.dto.CreateUserDto;
import com.evandersondev.ecommerce.entities.BillingAddressEntity;
import com.evandersondev.ecommerce.entities.UserEntity;
import com.evandersondev.ecommerce.repository.BillingAddressRepository;
import com.evandersondev.ecommerce.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BillingAddressRepository billingAddressRepository;

    public UserService(UserRepository userRepository, BillingAddressRepository billingAddressRepository) {
        this.userRepository = userRepository;
        this.billingAddressRepository = billingAddressRepository;
    }

    public UserEntity createUser(CreateUserDto dto) {
        var billingAddress = new BillingAddressEntity();
        billingAddress.setAddress(dto.address());
        billingAddress.setNumber(dto.number());
        billingAddress.setComplement(dto.complement());

        var savedBillingAddress = this.billingAddressRepository.save(billingAddress);
        var user = new UserEntity();
        user.setName(dto.fullName());
        user.setBillingAddress(savedBillingAddress);

        return this.userRepository.save(user);
    }

}
