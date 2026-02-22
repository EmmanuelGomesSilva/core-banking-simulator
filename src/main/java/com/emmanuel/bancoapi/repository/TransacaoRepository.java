package com.emmanuel.bancoapi.repository;

import com.emmanuel.bancoapi.entity.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TransacaoRepository extends JpaRepository<Transacao, UUID> {
    List<Transacao> findByContaOrigemIdOrContaDestinoId(UUID origemId, UUID destinoId);
}
