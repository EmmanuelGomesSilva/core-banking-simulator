package com.emmanuel.bancoapi.service;

import com.emmanuel.bancoapi.dto.TransacaoRequestDTO;
import com.emmanuel.bancoapi.dto.TransacaoResponseDTO;
import com.emmanuel.bancoapi.entity.Conta;
import com.emmanuel.bancoapi.entity.Transacao;
import com.emmanuel.bancoapi.exception.ContaNaoEncontradaException;
import com.emmanuel.bancoapi.exception.RegraDeNegocioException;
import com.emmanuel.bancoapi.exception.SaldoInsuficienteException;
import com.emmanuel.bancoapi.exception.TransacaoNaoEncontradaException;
import com.emmanuel.bancoapi.repository.ContaRepository;
import com.emmanuel.bancoapi.repository.TransacaoRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Serviço responsável por executar operações financeiras.
 * Garante:
 * - Atomicidade das transações via @Transactional
 * - Atualização consistente de saldo
 * - Registro do histórico de transações
 * A entidade Conta cuida da própria lógica de saldo,
 * mantendo o domínio encapsulado e com comportamento (modelo rico).
 */

@Service
@AllArgsConstructor
public class TransacaoService {

    private final TransacaoRepository transacaoRepository;
    private final ContaRepository contaRepository;

    /**
     * Executa uma transação financeira baseada no tipo informado.
     * A operação é transacional para garantir que:
     * - Atualização de saldo
     * - Registro da transação
     * ocorram de forma atômica.
     * Caso qualquer exceção aconteça, todas as alterações são revertidas.
     */
    @Transactional
    public TransacaoResponseDTO criarTransacao(TransacaoRequestDTO dto) {
        Transacao transacao = switch (dto.tipo()) {
            case DEPOSITO -> realizarDeposito(dto);
            case SAQUE -> realizarSaque(dto);
            case TRANSFERENCIA -> realizarTransferencia(dto);

        };
        return TransacaoResponseDTO.fromEntity(transacao);
    }

    private Transacao realizarDeposito(TransacaoRequestDTO dto) {
        Conta origem = buscarConta(dto.contaOrigemId());
        origem.depositar(dto.valor());
        return salvarTransacao(dto, origem, null);
    }

    /**
     * Realiza um saque da conta.
     * Regras de negócio:
     * - Valor deve ser maior que zero.
     * - Saldo nunca pode ficar negativo.
     *
     * @throws SaldoInsuficienteException se não houver saldo disponível.
     */
    private Transacao realizarSaque(TransacaoRequestDTO dto) {
        Conta origem = buscarConta(dto.contaOrigemId());
        origem.sacar(dto.valor());
        return salvarTransacao(dto, origem, null);

    }

    /**
     * Executa uma transferência entre duas contas.
     * Regras:
     * - Conta destino é obrigatória.
     * - Conta origem e destino não podem ser iguais.
     * - A conta origem deve possuir saldo suficiente.
     * A atualização de saldo é feita pela entidade Conta.
     */
    private Transacao realizarTransferencia(TransacaoRequestDTO dto) {
        if (dto.contaDestinoId() == null) {
            throw new RegraDeNegocioException("Conta destino é obrigatória para transferência");
        }

        if (dto.contaOrigemId().equals(dto.contaDestinoId())) {
            throw new RegraDeNegocioException("Conta origem e destino não podem ser iguais");
        }
        Conta origem = buscarConta(dto.contaOrigemId());
        Conta destino = buscarConta(dto.contaDestinoId());

        origem.sacar(dto.valor());
        destino.depositar(dto.valor());

        return salvarTransacao(dto, origem, destino);
    }

    private Transacao salvarTransacao(TransacaoRequestDTO dto, Conta origem, Conta destino) {
        Transacao transacao = new Transacao();
        transacao.setTipo(dto.tipo());
        transacao.setContaOrigem(origem);
        transacao.setContaDestino(destino);
        transacao.setValor(dto.valor());
        return transacaoRepository.save(transacao);
    }

    private Conta buscarConta(UUID id) {
        return contaRepository.findById(id)
                .orElseThrow(() -> new ContaNaoEncontradaException("Conta não encontrada"));
    }

    public TransacaoResponseDTO buscarTransacaoPorId(UUID id) {
        Transacao transacao = transacaoRepository.findById(id)
                .orElseThrow(() -> new TransacaoNaoEncontradaException("Transação não encontrada"));
        return TransacaoResponseDTO.fromEntity(transacao);
    }

    public List<TransacaoResponseDTO> listarTransacoes() {
        return transacaoRepository.findAll()
                .stream()
                .map(TransacaoResponseDTO::fromEntity)
                .toList();
    }

    public List<TransacaoResponseDTO> encontrarPorContaOrigemOuDestino(UUID contaId) {buscarConta(contaId);
        return transacaoRepository.findByContaOrigemIdOrContaDestinoId(contaId, contaId)
                .stream()
                .map(TransacaoResponseDTO::fromEntity)
                .toList();

    }
}


