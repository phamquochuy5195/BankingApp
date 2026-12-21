package com.BankingApp.repository;

import com.BankingApp.entities.AuthUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthUserRepository extends JpaRepository<AuthUser, Long> {

    boolean existsByUsername(String username);

}
