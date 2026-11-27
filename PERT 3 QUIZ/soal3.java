import java.util.Scanner;

public class soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan total pembelian : Rp ");
        double totalBelanja = input.nextDouble();

        if(totalBelanja > 100000) {
            double diskon = totalBelanja * 0.10;
            double totalBayar = totalBelanja - diskon;
            System.out.println("Anda dapat diskon 10% Rp " + diskon);
            System.out.println("Total bayar : Rp " + totalBayar);
        } else {
            System.out.println("total yang harus dibayar: Rp " + totalBelanja);
        }
    }
}