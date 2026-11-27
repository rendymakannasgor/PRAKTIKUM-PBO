import java.util.Scanner;

public class soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan Bilangan Pertama: ");
        int bil1 = input.nextInt();
        System.out.println("Masukkan Bilangan Kedua: ");
        int bil2 = input.nextInt();

        if (bil1 > bil2) {
            System.out.println("Bilangan terbesar adalah: " + bil1);
        } else {
            System.out.println("Bilangan terbesar adalah: " + bil2);
        }
    }
}