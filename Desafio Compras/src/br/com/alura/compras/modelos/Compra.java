package br.com.alura.compras.modelos;

public class Compra {
    
    private String descricao;
    private double valor;
    
    public Compra(String descricao, double valor) {
        this.descricao = descricao;
        this.valor = valor;
    }
    
    public String getDescricao() {
        return this.descricao;
    }
    
    public double getValor() {
        return this.valor;
    }
    
}
