package com.emmanuel.bancoapi.repository;

import com.emmanuel.bancoapi.entity.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ContaRepository extends JpaRepository<Conta, UUID> {
    Optional<Conta> findTopByOrderByNumeroContaDesc();
}
