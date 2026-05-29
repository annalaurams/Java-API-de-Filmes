package br.com.alura.screenmatch.modelos;

import br.com.alura.screenmatch.calculos.Classificavel;

public class Filme extends Titulo implements Classificavel {

    private String diretor;

    public Filme() {
    }

    public Filme(String nome, int anoDeLancamento, int duracaoEmMinutos) {
        super(nome, anoDeLancamento, duracaoEmMinutos);
    }

    public Filme(String nome, int anoDeLancamento, int duracaoEmMinutos, String diretor) {
        super(nome, anoDeLancamento, duracaoEmMinutos);
        this.diretor = diretor;
    }

    public String getDiretor() {
        return this.diretor;
    }

    public void setDiretor(String diretor) {
        this.diretor = diretor;
    }

    @Override
    public int getClassificacao() {
        return (int) (pegaMedia() / 2);
    }
    
}