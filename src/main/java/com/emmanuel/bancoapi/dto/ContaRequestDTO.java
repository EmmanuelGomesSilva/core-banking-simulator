package com.emmanuel.bancoapi.dto;

import com.emmanuel.bancoapi.entity.TipoConta;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ContaRequestDTO(

        @NotNull(message = "Cliente é obrigatório")
        UUID clienteId,

        @NotNull(message = "Tipo de conta é obrigatório")
        TipoConta tipoConta
) {
}
