package com.banco.sistema_bancario.repository;

import com.banco.sistema_bancario.entities.Account;
import com.banco.sistema_bancario.enums.AccountStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account,Long> {

    Optional<Account> findByClient_Cpf(String cpf);


    List<Account> findByStatusAndDeactivationDateLessThanEqual(
            AccountStatus status,
            LocalDateTime date
    );

}
