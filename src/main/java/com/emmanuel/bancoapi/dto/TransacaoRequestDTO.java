package com.emmanuel.bancoapi.dto;

import com.emmanuel.bancoapi.entity.TipoTransacao;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record TransacaoRequestDTO(
        TipoTransacao tipo,
        UUID contaOrigemId,
        UUID contaDestinoId,

        @Positive
        BigDecimal valor
) {
}
