import java.time.Year;

public class Data {
    private int mes;
    private int dia;
    private int ano;

    public Data(int dia, int mes, int ano) {
        this.ano = ano;

        if (mes >= 1 && mes <= 12) {
            this.mes = mes;
        } else {
            System.out.println("Mês inválido. Ajustado para 1.");
            this.mes = 1;
        }

        if (dia >= 1 && dia <= diasNoMes(this.mes, this.ano)) {
            this.dia = dia;
        } else {
            System.out.println("Dia inválido para o mês informado. Ajustado para 1.");
            this.dia = 1;
        }
    }

    private int diasNoMes(int mes, int ano) {
        switch (mes) {
            case 2:
                return Year.isLeap(ano) ? 29 : 28;
            case 4:
            case 6:
            case 9:
            case 11:
                return 30;
            default:
                return 31;
        }
    }

    public int getMes() {
        return mes;
    }

    public int getDia() {
        return dia;
    }

    public int getAno() {
        return ano;
    }

    public void setMes(int mes) {
        if (mes >= 1 && mes <= 12) {
            this.mes = mes;
        }
    }

    public void setDia(int dia) {
        if (dia >= 1 && dia <= diasNoMes(this.mes, this.ano)) {
            this.dia = dia;
        }
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public void displayData() {
        System.out.println(dia + "/" + mes + "/" + ano);
    }
}