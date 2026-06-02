package com.example.projeto_2_modulo_8.controller;

import com.example.projeto_2_modulo_8.model.Autor;
import com.example.projeto_2_modulo_8.service.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("autor")
public class AutorController {

    @Autowired
    private AutorService autorService;

    @PostMapping
    public void cadastrar(@RequestBody Autor autor) {
        autorService.cadastrar(autor);
    }

    @GetMapping
    public ResponseEntity<List<Autor>> listarTodos() {
        return ResponseEntity.ok(autorService.listarTodos());
    }

    @GetMapping("/{id}")
    public Autor buscarPorId(@PathVariable("id") Long id) {
        return autorService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public void atualizarAutor(
            @PathVariable ("id") Long id,
            @RequestBody Autor autor) {
        autorService.atualizarAutor(id, autor);
    }

    @DeleteMapping("/{id}")
    public void deletarAutor(@PathVariable ("id") Long id) {
        autorService.deletarAutor(id);
    }
}
