package com.uninter.baozistore.br.service;
import com.uninter.baozistore.br.model.Produto;
import com.uninter.baozistore.br.repository.ProdutoRepository;
import com.uninter.baozistore.br.repository.CategoriaRepository;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ProdutoService {

    private final ProdutoRepository repository;
    private final CategoriaRepository categoriaRepository;

    public ProdutoService(
            ProdutoRepository repository,
            CategoriaRepository categoriaRepository) {
        this.repository = repository;
        this.categoriaRepository = categoriaRepository;
    }

    public Produto salvar(Produto produto) {

        Long categoriaId = produto.getCategoria().getId();

        var categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() ->
                    new EntityNotFoundException(
                        "Categoria não encontrada: " + categoriaId
                    )
                );

        produto.setCategoria(categoria);

        return repository.save(produto);
    }

    @Transactional(readOnly = true)
    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Produto buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new EntityNotFoundException(
                        "Produto não encontrado: " + id
                    )
                );
    }

    public void excluir(Long id) {
        Produto produto = buscarPorId(id);
        repository.delete(produto);
    }

    @Transactional(readOnly = true)
    public List<Produto> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    @Transactional(readOnly = true)
    public List<Produto> buscarPorCategoria(Long categoriaId) {
        return repository.findByCategoriaId(categoriaId);
    }
}
