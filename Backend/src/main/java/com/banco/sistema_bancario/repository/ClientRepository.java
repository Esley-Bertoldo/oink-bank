package com.banco.sistema_bancario.repository;

import com.banco.sistema_bancario.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {

    boolean existsByCpf(String cpf);

    boolean existsByEmail(String email);
}
