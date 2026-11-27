import java.util.Scanner;

public class main {
    public static void main(String [] args) {
        Scanner input = new Scanner (System.in);

        System.out.println("NIM         : ");
        String nim = input.nextLine();

        System.out.println("Nama        : ");
        String nama = input.nextLine();

        System.out.println("Nilai Tugas : ");
        int tugas = input.nextInt();

        System.out.println("Nilai Uts   : ");
        int uts = input.nextInt();

        System.out.println("Nilai Uas   : ");
        int uas = input.nextInt();

        Mahasiswa mhs = new Mahasiswa(nim, nama, tugas, uts, uas);

        System.out.println();
        mhs.tampilkanData();
    }
}