package org.example;

public class FaturaTeste {

    public static void main(String[] args) {

        Fatura fatura1 = new Fatura("001", "Mouse Gamer", 2, 120.0);
        Fatura fatura2 = new Fatura("002", "Teclado Mecânico", 1, 350.0);

        System.out.println("FATURA 1");
        System.out.println("Número: " + fatura1.getNumero());
        System.out.println("Descrição: " + fatura1.getDescricao());
        System.out.println("Quantidade: " + fatura1.getQuantidade());
        System.out.println("Preço por item: " + fatura1.getPrecoPorItem());
        System.out.println("Total da fatura: " + fatura1.getTotalFatura());

        System.out.println();

        System.out.println("FATURA 2");
        System.out.println("Número: " + fatura2.getNumero());
        System.out.println("Descrição: " + fatura2.getDescricao());
        System.out.println("Quantidade: " + fatura2.getQuantidade());
        System.out.println("Preço por item: " + fatura2.getPrecoPorItem());
        System.out.println("Total da fatura: " + fatura2.getTotalFatura());
    }
}