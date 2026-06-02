package com.example.projeto_2_modulo_8.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tb_livro")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    private String titulo;
    private Integer anoPublicacao;
    private String sobre;
    private String linguaOriginal;
    private Integer quantidadePaginas;

    public Livro() {
    }

    public Livro(Long id, Autor autor, String titulo, Integer anoPublicacao, String sobre, String linguaOriginal, Integer quantidadePaginas) {
        this.id = id;
        this.autor = autor;
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
        this.sobre = sobre;
        this.linguaOriginal = linguaOriginal;
        this.quantidadePaginas = quantidadePaginas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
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
