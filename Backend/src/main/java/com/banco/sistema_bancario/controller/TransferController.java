
package com.banco.sistema_bancario.controller;

import com.banco.sistema_bancario.dto.transfer.TransferRequestDTO;
import com.banco.sistema_bancario.service.TransferService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping
    public ResponseEntity<Void> transfer(@RequestBody @Valid TransferRequestDTO dto) {

        transferService.transfer(dto);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}
