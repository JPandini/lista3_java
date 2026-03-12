package org.example;

public class Main {
    public static void main(String[] args) {

        Fatura f = new Fatura("001", "Mouse", 2, 50.0);

        System.out.println("Numero: " + f.getNumero());
        System.out.println("Descricao: " + f.getDescricao());
        System.out.println("Total: " + f.getTotalFatura());
    }
}