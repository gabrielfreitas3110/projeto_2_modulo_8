package com.example.projeto_2_modulo_8.service;

import com.example.projeto_2_modulo_8.model.Autor;
import com.example.projeto_2_modulo_8.model.Livro;
import com.example.projeto_2_modulo_8.model.dto.LivroResponseDTO;
import com.example.projeto_2_modulo_8.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    @Autowired
    private AutorService autorService;

    public void cadastrar(Livro livro) {
        livroRepository.save(livro);
    }

    public List<LivroResponseDTO> listarTodas() {
        List<Livro> livros =  livroRepository.findAll();
        List<LivroResponseDTO> livroResponseDTOS = new ArrayList<>();

        livros.forEach(livro -> {
            LivroResponseDTO livroResponseDTO = new LivroResponseDTO(livro);
            livroResponseDTOS.add(livroResponseDTO);
        });

        return livroResponseDTOS;
    }

    public Livro buscarPorId(Long id) {
        //return livroRepository.findById(id).get();
        Optional<Livro> livro = livroRepository.findById(id);
        return livroRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Livro não encontrada"));
    }

    public void atualizarLivro(Long id, Livro livro) {
        Livro livroBase = buscarPorId(id);
        livroBase.setAnoPublicacao(livro.getAnoPublicacao());
        livroBase.setSobre(livro.getSobre());
        livroBase.setTitulo(livro.getTitulo());
        livroBase.setLinguaOriginal(livro.getLinguaOriginal());
        livroBase.setQuantidadePaginas(livro.getQuantidadePaginas());

        Autor autorBase = autorService.buscarPorId(livro.getAutor().getId());
        livroBase.setAutor(autorBase);

        livroRepository.save(livroBase);
    }

    public void deletarLivro(Long id) {
        livroRepository.deleteById(id);
    }
}
