package com.emmanuel.bancoapi.controller;

import com.emmanuel.bancoapi.dto.ContaRequestDTO;
import com.emmanuel.bancoapi.dto.ContaResponseDTO;
import com.emmanuel.bancoapi.entity.Conta;
import com.emmanuel.bancoapi.service.ContaService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/contas")
@AllArgsConstructor
public class ContaController {

    private final ContaService contaService;

    @PostMapping
    public ResponseEntity<ContaResponseDTO> criar(@RequestBody ContaRequestDTO dto) {
        Conta conta = contaService.criarConta(
                dto.clienteId(),
                dto.tipoConta());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ContaResponseDTO.fromEntity(conta));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContaResponseDTO> buscar(@PathVariable UUID id) {

        Conta conta = contaService.buscarPorId(id);
        ContaResponseDTO response = ContaResponseDTO.fromEntity(conta);
        return ResponseEntity.ok(response);
    }
}
