package com.example.projeto_2_modulo_8.repository;

import com.example.projeto_2_modulo_8.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
}
