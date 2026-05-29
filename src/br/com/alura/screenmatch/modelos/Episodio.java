package br.com.alura.screenmatch.modelos;

import br.com.alura.screenmatch.calculos.Classificavel;

public class Episodio implements Classificavel {

    private int numero;
    private Serie serie;
    private Serie noome;
    private int totalVisualizacoes;

    public Episodio() {
    }

    public Episodio(int numero, Serie serie) {
        this.numero = numero;
        this.serie = serie;
    }

    public Episodio(int numero, Serie serie, int totalVisualizacoes) {
        this.numero = numero;
        this.serie = serie;
        this.totalVisualizacoes = totalVisualizacoes;
    }


    public int getNumero() {
        return this.numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Serie getSerie() {
        return this.serie;
    }

    public void setSerie(Serie serie) {
        this.serie = serie;
    }


    @Override
    public int getClassificacao() {
        if(totalVisualizacoes > 100) {
            return 4;
        } else {
            return 2;
        }
    }
}