package com.uninter.baozistore.br.repository;
import com.uninter.baozistore.br.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository
        extends JpaRepository<Categoria, Long> {

}
