package com.emmanuel.bancoapi.service;

import com.emmanuel.bancoapi.entity.Cliente;
import com.emmanuel.bancoapi.entity.Conta;
import com.emmanuel.bancoapi.entity.TipoConta;
import com.emmanuel.bancoapi.exception.ClienteNaoEncontradoException;
import com.emmanuel.bancoapi.exception.ContaNaoEncontradaException;
import com.emmanuel.bancoapi.repository.ClienteRepository;
import com.emmanuel.bancoapi.repository.ContaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ContaService {

    private final ContaRepository contaRepository;
    private final ClienteRepository clienteRepository;


    private String gerarNumeroConta() {

        return contaRepository.findTopByOrderByNumeroContaDesc()
                .map(conta -> String.valueOf(
                        Long.parseLong(conta.getNumeroConta()) + 1
                ))
                .orElse("100000");
    }

    public Conta criarConta(UUID clienteId, TipoConta tipoConta) {

        Cliente existente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado"));

        Conta conta = new Conta();

        conta.setNumeroConta(gerarNumeroConta());
        conta.setSaldo(BigDecimal.ZERO);
        conta.setTipoConta(tipoConta);
        conta.setCliente(existente);

        return contaRepository.save(conta);

    }

    public Conta buscarPorId(UUID id) {
        Conta existente = contaRepository.findById(id)
                .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));
        return existente;

    }
}
