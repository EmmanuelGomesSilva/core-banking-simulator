package com.emmanuel.bancoapi.dto;

import com.emmanuel.bancoapi.entity.Cliente;

import java.util.UUID;

public record ClienteResponseDTO(
        UUID id,
        String nome,
        String cpf,
        String email) {


    public static ClienteResponseDTO fromEntity(Cliente cliente){
        return new ClienteResponseDTO(
                cliente.getId(),
                cliente.getNome(),
                cliente.getCpf(),
                cliente.getEmail()
        );
    }
}
