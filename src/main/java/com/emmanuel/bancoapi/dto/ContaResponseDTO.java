package com.emmanuel.bancoapi.dto;

import com.emmanuel.bancoapi.entity.Conta;
import com.emmanuel.bancoapi.entity.TipoConta;

import java.math.BigDecimal;
import java.util.UUID;

public record ContaResponseDTO(
        UUID id,
        String numeroConta,
        BigDecimal saldo,
        TipoConta tipoConta,
        UUID clienteId) {

    public static ContaResponseDTO fromEntity(Conta conta){
        return new ContaResponseDTO(
                conta.getId(),
                conta.getNumeroConta(),
                conta.getSaldo(),
                conta.getTipoConta(),
                conta.getCliente().getId()
        );
    }
}
