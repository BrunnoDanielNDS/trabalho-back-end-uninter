package com.uninter.baozistore.br.service;
import com.uninter.baozistore.br.model.Cliente;
import com.uninter.baozistore.br.repository.ClienteRepository;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public Cliente salvar(Cliente cliente) {

        repository.findByEmail(cliente.getEmail())
                .ifPresent(existente -> {
                    if (!existente.getId().equals(cliente.getId())) {
                        throw new IllegalArgumentException(
                            "E-mail já cadastrado."
                        );
                    }
                });

        repository.findByCpf(cliente.getCpf())
                .ifPresent(existente -> {
                    if (!existente.getId().equals(cliente.getId())) {
                        throw new IllegalArgumentException(
                            "CPF já cadastrado."
                        );
                    }
                });

        return repository.save(cliente);
    }

    @Transactional(readOnly = true)
    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Cliente buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new EntityNotFoundException(
                        "Cliente não encontrado: " + id
                    )
                );
    }

    public void excluir(Long id) {
        Cliente cliente = buscarPorId(id);
        repository.delete(cliente);
    }
}

