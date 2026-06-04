package com.example.projeto_2_modulo_8.controller;

import com.example.projeto_2_modulo_8.model.Livro;
import com.example.projeto_2_modulo_8.model.dto.LivroResponseDTO;
import com.example.projeto_2_modulo_8.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("livro")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @PostMapping
    public void cadastrar(@RequestBody Livro livro) {
        livroService.cadastrar(livro);
    }

    @GetMapping
    public ResponseEntity<List<LivroResponseDTO>> listarTodas() {
        return ResponseEntity.ok(livroService.listarTodas());
    }

    @GetMapping("/{id}")
    public Livro buscarPorId(@PathVariable("id") Long id) {
        return livroService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public void atualizarLivro(
            @PathVariable ("id") Long id,
            @RequestBody Livro livro) {
        livroService.atualizarLivro(id, livro);
    }

    @DeleteMapping("/{id}")
    public void deletarLivro(@PathVariable ("id") Long id) {
        livroService.deletarLivro(id);
    }
}
