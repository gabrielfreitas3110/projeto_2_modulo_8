package com.example.projeto_2_modulo_8.repository;

import com.example.projeto_2_modulo_8.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
}
