package com.emmanuel.bancoapi.controller;

import com.emmanuel.bancoapi.dto.ClienteRequestDTO;
import com.emmanuel.bancoapi.dto.ClienteResponseDTO;
import com.emmanuel.bancoapi.entity.Cliente;
import com.emmanuel.bancoapi.service.ClienteService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/clientes")
@AllArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> salvar(@RequestBody @Valid ClienteRequestDTO dto) {

        Cliente cliente = new Cliente();
        cliente.setNome(dto.nome());
        cliente.setCpf(dto.cpf());
        cliente.setEmail(dto.email());

        Cliente salvo = clienteService.salvar(cliente);

        ClienteResponseDTO response = ClienteResponseDTO.fromEntity(salvo);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(salvo.getId())
                .toUri();

        return ResponseEntity.created(uri).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listar() {

        List<Cliente> list = clienteService.listar();

        List<ClienteResponseDTO> dtoList = list.stream() //Transforma a lista em fluxo
                .map(ClienteResponseDTO::fromEntity) // Para cada cliente, chama: ClienteResponseDTO.fromEntity(cliente)
                .toList(); // Cria nova lista com os DTOs

        return ResponseEntity.ok(dtoList);

    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> buscarPorId(@PathVariable UUID id) {
        ClienteResponseDTO encontrado =
                ClienteResponseDTO.fromEntity(clienteService.buscarPorId(id));

        return ResponseEntity.ok(encontrado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> atualizar(
            @PathVariable UUID id,
            @RequestBody @Valid ClienteRequestDTO dto) {

        Cliente cliente = new Cliente();
        cliente.setNome(dto.nome());
        cliente.setCpf(dto.cpf());
        cliente.setEmail(dto.email());

        Cliente atualizado = clienteService.atualizar(id, cliente);

        return ResponseEntity.ok(
                ClienteResponseDTO.fromEntity(atualizado)
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable UUID id) {
        clienteService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
