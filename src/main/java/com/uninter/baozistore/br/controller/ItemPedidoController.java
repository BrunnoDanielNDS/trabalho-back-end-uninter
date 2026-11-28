package com.uninter.baozistore.br.controller;
import com.uninter.baozistore.br.model.ItemPedido;
import com.uninter.baozistore.br.service.ItemPedidoService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
// URL > itens-pedido
@RestController
@RequestMapping("/itens-pedido")
public class ItemPedidoController {

    private final ItemPedidoService service;

    public ItemPedidoController(ItemPedidoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ItemPedido> cadastrar(
            @Valid @RequestBody ItemPedido item) {

        ItemPedido novoItem = service.salvar(item);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(novoItem);
    }

    @GetMapping
    public ResponseEntity<List<ItemPedido>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemPedido> buscarPorId(
            @PathVariable Long id) {

        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        service.excluir(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/pedido/{pedidoId}")
    public ResponseEntity<List<ItemPedido>> buscarPorPedido(
            @PathVariable Long pedidoId) {

        return ResponseEntity.ok(
                service.buscarPorPedido(pedidoId)
        );
    }

    @GetMapping("/produto/{produtoId}")
    public ResponseEntity<List<ItemPedido>> buscarPorProduto(
            @PathVariable Long produtoId) {

        return ResponseEntity.ok(
                service.buscarPorProduto(produtoId)
        );
    }
}
