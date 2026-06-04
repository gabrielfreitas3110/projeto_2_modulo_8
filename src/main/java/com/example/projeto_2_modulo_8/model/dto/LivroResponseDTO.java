package com.example.projeto_2_modulo_8.model.dto;

import com.example.projeto_2_modulo_8.model.Livro;

public class LivroResponseDTO {
    private Long id;
    private String titulo;
    private Integer anoPublicacao;
    private String sobre;
    private String linguaOriginal;
    private Integer quantidadePaginas;

    public LivroResponseDTO() {
    }

    public LivroResponseDTO(Long id, String titulo, Integer anoPublicacao, String sobre, String linguaOriginal, Integer quantidadePaginas) {
        this.id = id;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.sobre = sobre;
        this.linguaOriginal = linguaOriginal;
        this.quantidadePaginas = quantidadePaginas;
    }

    public LivroResponseDTO(Livro livro) {
        this.id = livro.getId();
        this.titulo = livro.getTitulo();
        this.anoPublicacao = livro.getAnoPublicacao();
        this.sobre = livro.getSobre();
        this.linguaOriginal = livro.getLinguaOriginal();
        this.quantidadePaginas = livro.getQuantidadePaginas();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public String getSobre() {
        return sobre;
    }

    public void setSobre(String sobre) {
        this.sobre = sobre;
    }

    public String getLinguaOriginal() {
        return linguaOriginal;
    }

    public void setLinguaOriginal(String linguaOriginal) {
        this.linguaOriginal = linguaOriginal;
    }

    public Integer getQuantidadePaginas() {
        return quantidadePaginas;
    }

    public void setQuantidadePaginas(Integer quantidadePaginas) {
        this.quantidadePaginas = quantidadePaginas;
    }
}
