public class EmpregadoTeste {

    public static void main(String[] args) {

        Empregado emp1 = new Empregado("João", "Silva", 3000);
        Empregado emp2 = new Empregado("Maria", "Oliveira", 4500);

        System.out.println("SALÁRIO ANUAL ANTES DO AUMENTO");
        System.out.println(emp1.getNome() + ": " + emp1.getSalarioAnual());
        System.out.println(emp2.getNome() + ": " + emp2.getSalarioAnual());

        emp1.setSalarioMensal(emp1.getSalarioMensal() * 1.10);
        emp2.setSalarioMensal(emp2.getSalarioMensal() * 1.10);

        System.out.println();
        System.out.println("SALÁRIO ANUAL APÓS AUMENTO DE 10%");
        System.out.println(emp1.getNome() + ": " + emp1.getSalarioAnual());
        System.out.println(emp2.getNome() + ": " + emp2.getSalarioAnual());
    }
}