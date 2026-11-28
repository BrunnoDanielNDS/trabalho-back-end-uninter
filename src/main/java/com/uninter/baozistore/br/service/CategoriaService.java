package com.uninter.baozistore.br.service;
import com.uninter.baozistore.br.model.Categoria;
import com.uninter.baozistore.br.repository.CategoriaRepository;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public Categoria salvar(Categoria categoria) {
        return repository.save(categoria);
    }

    @Transactional(readOnly = true)
    public List<Categoria> listarTodos() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Categoria buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new EntityNotFoundException(
                        "Categoria não encontrada: " + id
                    )
                );
    }

    public void excluir(Long id) {
        Categoria categoria = buscarPorId(id);
        repository.delete(categoria);
    }
}
