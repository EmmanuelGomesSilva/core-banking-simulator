package com.emmanuel.bancoapi.dto;

import com.emmanuel.bancoapi.entity.TipoTransacao;
import com.emmanuel.bancoapi.entity.Transacao;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record TransacaoResponseDTO(
        UUID id,
        TipoTransacao tipo,
        BigDecimal valor,
        LocalDateTime dataHora,
        UUID contaOrigemid,
        UUID contaDestinoId) {

    public static TransacaoResponseDTO fromEntity(Transacao transacao){
        return new TransacaoResponseDTO(
                transacao.getId(),
                transacao.getTipo(),
                transacao.getValor(),
                transacao.getDataHora(),
                transacao.getContaOrigem() != null ? transacao.getContaOrigem().getId() : null,
                transacao.getContaDestino() != null ? transacao.getContaDestino().getId() : null
        );
    }
}
