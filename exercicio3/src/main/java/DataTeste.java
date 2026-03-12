public class DataTeste {

    public static void main(String[] args) {

        Data data1 = new Data(15, 3, 2024);
        Data data2 = new Data(29, 2, 2024); // ano bissexto
        Data data3 = new Data(31, 4, 2023); // data inválida

        System.out.println("Datas criadas:");

        data1.displayData();
        data2.displayData();
        data3.displayData();
    }
}