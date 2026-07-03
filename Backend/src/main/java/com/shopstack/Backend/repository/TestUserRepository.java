package com.shopstack.Backend.repository;

import com.shopstack.Backend.entity.TestUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TestUserRepository
        extends JpaRepository<TestUser, Long> {
}