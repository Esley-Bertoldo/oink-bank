
package com.banco.sistema_bancario.controller;

import com.banco.sistema_bancario.dto.account.AccountResponseDTO;
import com.banco.sistema_bancario.dto.transfer.TransferStatementDTO;
import com.banco.sistema_bancario.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @GetMapping("/client/{cpf}")
    public ResponseEntity<AccountResponseDTO> findByClientCpf(@PathVariable String cpf) {

        AccountResponseDTO response = accountService.findByClientCpf(cpf);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/client/{cpf}/statement")
    public ResponseEntity<List<TransferStatementDTO>> getStatement(@PathVariable String cpf) {

        List<TransferStatementDTO> response = accountService.getStatement(cpf);

        return ResponseEntity.ok(response);
    }


    @PatchMapping("/client/{cpf}/deactivate")
    public ResponseEntity<Void> deactivateAccount(@PathVariable String cpf) {

        accountService.deactivateAccount(cpf);

        return ResponseEntity.noContent().build();
    }


    @PatchMapping("/client/{cpf}/reactivate")
    public ResponseEntity<Void> reactivateAccount(@PathVariable String cpf) {

        accountService.reactivateAccount(cpf);

        return ResponseEntity.noContent().build();
    }


}
