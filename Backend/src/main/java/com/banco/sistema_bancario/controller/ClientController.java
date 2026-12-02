
package com.banco.sistema_bancario.controller;

import com.banco.sistema_bancario.dto.client.ClientRegistrationRequestDTO;
import com.banco.sistema_bancario.dto.client.ClientRegistrationResponseDTO;
import com.banco.sistema_bancario.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @PostMapping(value = "/register")
    public ResponseEntity<ClientRegistrationResponseDTO> register(@Valid @RequestBody ClientRegistrationRequestDTO dto) {

        ClientRegistrationResponseDTO response = clientService.register(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
