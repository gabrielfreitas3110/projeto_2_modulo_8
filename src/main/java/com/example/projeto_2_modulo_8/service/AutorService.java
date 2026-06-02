package com.example.projeto_2_modulo_8.service;

import com.example.projeto_2_modulo_8.model.Autor;
import com.example.projeto_2_modulo_8.model.Livro;
import com.example.projeto_2_modulo_8.repository.AutorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    public void cadastrar(Autor autor) {
        autorRepository.save(autor);
    }

    public List<Autor> listarTodos() {
        return autorRepository.findAll();
    }

    public Autor buscarPorId(Long id) {
        //return livroRepository.findById(id).get();
        //Optional<Autor> autor = autorRepository.findById(id);
        return autorRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Autor não encontrada"));
    }

    public void atualizarAutor(Long id, Autor autorAtualizar) {
        Autor autorBase = buscarPorId(id);

        autorBase.setNome(autorAtualizar.getNome());
        autorBase.setSobre(autorAtualizar.getSobre());
        autorBase.setDataNascimento(autorAtualizar.getDataNascimento());
        autorBase.setNacionalidade(autorAtualizar.getNacionalidade());
        autorBase.setInfluenciadoPor(autorAtualizar.getInfluenciadoPor());
        autorRepository.save(autorBase);
    }

    public void deletarAutor(Long id) {
        autorRepository.deleteById(id);
    }

}
