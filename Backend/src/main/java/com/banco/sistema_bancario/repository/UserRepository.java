package com.banco.sistema_bancario.repository;

import com.banco.sistema_bancario.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByClient_Cpf(String cpf);
}
