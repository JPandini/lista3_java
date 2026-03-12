package org.example;

public class Fatura {

    private String numero;
    private String descricao;
    private int quantidade;
    private double  precoPorItem;

    public Fatura(String numero, String descricao, int quantidade, double  precoPorItem) {
        this.numero = numero;
        this.descricao = descricao;

        if (quantidade < 0) {
            this.quantidade = 0;
        } else {
            this.quantidade = quantidade;
        }

        if (precoPorItem < 0) {
            this.precoPorItem = 0.0;
        } else {
            this.precoPorItem = precoPorItem;
        }
    }

    public String getNumero() {
        return numero;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getPrecoPorItem() {
        return precoPorItem;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade < 0) {
            this.quantidade = 0;
        } else {
            this.quantidade = quantidade;
        }
    }

    public void setPrecoPorItem(double  precoPorItem) {
        if (precoPorItem < 0) {
            this.precoPorItem = 0.0;
        } else {
            this.precoPorItem = precoPorItem;
        }
    }

    public double getTotalFatura() {
        return quantidade * precoPorItem;
    }
}