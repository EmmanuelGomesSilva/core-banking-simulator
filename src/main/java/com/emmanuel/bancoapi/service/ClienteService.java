package com.emmanuel.bancoapi.service;

import com.emmanuel.bancoapi.entity.Cliente;
import com.emmanuel.bancoapi.exception.ClienteDuplicadoException;
import com.emmanuel.bancoapi.exception.ClienteNaoEncontradoException;
import com.emmanuel.bancoapi.repository.ClienteRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@AllArgsConstructor
public class ClienteService {

    private ClienteRepository clienteRepository;

    public Cliente salvar(Cliente cliente) {
        Optional<Cliente> existente = clienteRepository.findByCpf(cliente.getCpf());

        // Existe algum cliente com esse CPF cujo ID seja diferente deste ID informado?
        if (clienteRepository.existsByCpfAndIdNot(cliente.getCpf(), cliente.getId())) {
            throw new ClienteDuplicadoException("CPF já cadastrado");
        }

        if (existente.isPresent()) {
            throw new ClienteDuplicadoException("Cliente já cadastrado");
        }
        return clienteRepository.save(cliente);
    }

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    public Cliente buscarPorId(UUID id) {
        Cliente existente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado"));

        return existente;
    }

    public Cliente atualizar(UUID id, Cliente cliente) {
        Cliente existente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado"));

        existente.setNome(cliente.getNome());
        existente.setCpf(cliente.getCpf());
        existente.setEmail(cliente.getEmail());

        return clienteRepository.save(existente);
    }

    public void deletar(UUID id) {
        Cliente existente = clienteRepository.findById(id)
                .orElseThrow(() -> new ClienteNaoEncontradoException("Cliente não encontrado"));

        clienteRepository.delete(existente);
    }


}
