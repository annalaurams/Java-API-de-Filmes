package br.com.alura.compras.modelos;

import java.util.ArrayList;

public class CartaoDeCredito {
    
    private double limite;
    private double saldo;
    private ArrayList<Compra> compras;
    
    public CartaoDeCredito(double limite) {
        this.limite = limite;
        this.saldo = limite;
        this.compras = new ArrayList<>();
    }
    
    public boolean lancaCompra(Compra compra) {
        if (compra.getValor() <= this.saldo) {
            this.saldo -= compra.getValor();
            this.compras.add(compra);
            return true;
        }
        return false;
    }
    
    public double getSaldo() {
        return this.saldo;
    }
    
    public ArrayList<Compra> getCompras() {
        return this.compras;
    }
    
}
