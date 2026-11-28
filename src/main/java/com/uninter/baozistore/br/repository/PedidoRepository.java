package com.uninter.baozistore.br.repository;
import com.uninter.baozistore.br.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PedidoRepository
        extends JpaRepository<Pedido, Long> {

    List<Pedido> findByClienteId(Long clienteId);

    List<Pedido> findByStatusIgnoreCase(String status);
}
