package com.uninter.baozistore.br.service;
import com.uninter.baozistore.br.model.ItemPedido;
import com.uninter.baozistore.br.repository.ItemPedidoRepository;
import com.uninter.baozistore.br.repository.PedidoRepository;
import com.uninter.baozistore.br.repository.ProdutoRepository;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ItemPedidoService {

    private final ItemPedidoRepository repository;
    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;

    public ItemPedidoService(
            ItemPedidoRepository repository,
            PedidoRepository pedidoRepository,
            ProdutoRepository produtoRepository) {
        this.repository = repository;
        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
    }

    public ItemPedido salvar(ItemPedido item) {

        Long pedidoId = item.getPedido().getId();
        Long produtoId = item.getProduto().getId();

        var pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() ->
                    new EntityNotFoundException(
                        "Pedido não encontrado: " + pedidoId
                    )
                );

        var produto = produtoRepository.findById(produtoId)
                .orElseThrow(() ->
                    new EntityNotFoundException(
                        "Produto não encontrado: " + produtoId
                    )
                );

        if (item.getQuantidade() > produto.getQuantidadeEstoque()) {
            throw new IllegalArgumentException(
                "Estoque insuficiente para o produto."
            );
        }

        item.setPedido(pedido);
        item.setProduto(produto);

        // Preserva o preço praticado no momento da compra
        item.setPrecoUnitario(produto.getPreco());

        return repository.save(item);
    }

    @Transactional(readOnly = true)
    public List<ItemPedido> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public ItemPedido buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new EntityNotFoundException(
                        "Item do pedido não encontrado: " + id
                    )
                );
    }

    public void excluir(Long id) {
        ItemPedido item = buscarPorId(id);
        repository.delete(item);
    }

    @Transactional(readOnly = true)
    public List<ItemPedido> buscarPorPedido(Long pedidoId) {
        return repository.findByPedidoId(pedidoId);
    }

    @Transactional(readOnly = true)
    public List<ItemPedido> buscarPorProduto(Long produtoId) {
        return repository.findByProdutoId(produtoId);
    }
}

