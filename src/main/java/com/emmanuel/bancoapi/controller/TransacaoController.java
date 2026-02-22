package com.emmanuel.bancoapi.controller;

import com.emmanuel.bancoapi.dto.TransacaoRequestDTO;
import com.emmanuel.bancoapi.dto.TransacaoResponseDTO;
import com.emmanuel.bancoapi.service.TransacaoService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/transacoes")
@AllArgsConstructor
public class TransacaoController {

    private final TransacaoService transacaoService;

    @PostMapping
    public ResponseEntity<TransacaoResponseDTO> criarTransacao(
            @RequestBody @Valid  TransacaoRequestDTO dto) {

        TransacaoResponseDTO response = transacaoService.criarTransacao(dto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.id())
                .toUri();

        return ResponseEntity.created(uri).body(response);

    }

    @GetMapping("/{id}")
    public ResponseEntity<TransacaoResponseDTO> buscarPorId(UUID id){
        return ResponseEntity.ok(transacaoService.buscarTransacaoPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<TransacaoResponseDTO>> listar(){
        return ResponseEntity.ok(transacaoService.listarTransacoes());
    }

    @GetMapping("/contas/{contaId}")
    public ResponseEntity<List<TransacaoResponseDTO>> encontrarContaOrigemOuDestino(UUID id){
        return ResponseEntity.ok(transacaoService.encontrarPorContaOrigemOuDestino(id));
    }


}
