package com.uninter.baozistore.br.service;
import com.uninter.baozistore.br.model.Pedido;
import com.uninter.baozistore.br.repository.PedidoRepository;
import com.uninter.baozistore.br.repository.ClienteRepository;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class PedidoService {

    private final PedidoRepository repository;
    private final ClienteRepository clienteRepository;

    public PedidoService(
            PedidoRepository repository,
            ClienteRepository clienteRepository) {
        this.repository = repository;
        this.clienteRepository = clienteRepository;
    }

    public Pedido salvar(Pedido pedido) {

        Long clienteId = pedido.getCliente().getId();

        var cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() ->
                    new EntityNotFoundException(
                        "Cliente não encontrado: " + clienteId
                    )
                );

        pedido.setCliente(cliente);

        if (pedido.getId() == null) {
            pedido.setDataPedido(LocalDateTime.now());
        }

        if (pedido.getValorTotal() == null) {
            pedido.setValorTotal(BigDecimal.ZERO);
        }

        if (pedido.getStatus() == null ||
                pedido.getStatus().isBlank()) {
            pedido.setStatus("PENDENTE");
        }

        return repository.save(pedido);
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Pedido buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new EntityNotFoundException(
                        "Pedido não encontrado: " + id
                    )
                );
    }

    public void excluir(Long id) {
        Pedido pedido = buscarPorId(id);
        repository.delete(pedido);
    }

    @Transactional(readOnly = true)
    public List<Pedido> buscarPorCliente(Long clienteId) {
        return repository.findByClienteId(clienteId);
    }

    @Transactional(readOnly = true)
    public List<Pedido> buscarPorStatus(String status) {
        return repository.findByStatusIgnoreCase(status);
    }
}

