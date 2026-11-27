import java.util.Scanner;

class Employee {
    String nama;
    double gajiPokok;

    Employee(String nama, double gajiPokok) {
        this.nama = nama;
        this.gajiPokok = gajiPokok;
    }

    double hitungGaji() {
        return gajiPokok;
    }

    void tampilkanInfo() {
        System.out.println("Nama : " + nama);
        System.out.println("Gaji : Rp" + hitungGaji());
    }
}

class Manager extends Employee {
    double tunjangan;

    Manager(String nama, double gajiPokok, double tunjangan) {
        super(nama, gajiPokok);
        this.tunjangan = tunjangan;
    }

    @Override
    double hitungGaji() {
        return gajiPokok + tunjangan;
    }

    void rapat() {
        System.out.println(nama + " memimpin rapat tim.");
    }
}

class Programmer extends Employee {
    double bonus;

    Programmer(String nama, double gajiPokok, double bonus) {
        super(nama, gajiPokok);
        this.bonus = bonus;
    }

    @Override
    double hitungGaji() {
        return gajiPokok + bonus;
    }

    void coding() {
        System.out.println(nama + " sedang menulis kode.");
    }
}

class Designer extends Employee {
    int jumlahProyek;

    Designer(String nama, double gajiPokok, int jumlahProyek) {
        super(nama, gajiPokok);
        this.jumlahProyek = jumlahProyek;
    }

    @Override
    double hitungGaji() {
        return gajiPokok + (jumlahProyek * 500000);
    }

    void mendesain() {
        System.out.println(nama + " sedang membuat desain.");
    }
}

// Multilevel: SeniorProgrammer -> Programmer -> Employee
class SeniorProgrammer extends Programmer {
    SeniorProgrammer(String nama, double gajiPokok, double bonus) {
        super(nama, gajiPokok, bonus);
    }

    void membimbingJunior() {
        System.out.println(nama + " membimbing programmer junior.");
    }
}

public class Quiz1_Employee {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Data Manager ===");
        System.out.print("Nama       : ");
        String nama1 = input.nextLine();
        System.out.print("Gaji pokok : ");
        double gaji1 = Double.parseDouble(input.nextLine());
        System.out.print("Tunjangan  : ");
        double tunjangan = Double.parseDouble(input.nextLine());
        Manager m = new Manager(nama1, gaji1, tunjangan);

        System.out.println("\n=== Data Programmer ===");
        System.out.print("Nama       : ");
        String nama2 = input.nextLine();
        System.out.print("Gaji pokok : ");
        double gaji2 = Double.parseDouble(input.nextLine());
        System.out.print("Bonus      : ");
        double bonus2 = Double.parseDouble(input.nextLine());
        Programmer p = new Programmer(nama2, gaji2, bonus2);

        System.out.println("\n=== Data Designer ===");
        System.out.print("Nama          : ");
        String nama3 = input.nextLine();
        System.out.print("Gaji pokok    : ");
        double gaji3 = Double.parseDouble(input.nextLine());
        System.out.print("Jumlah proyek : ");
        int proyek = Integer.parseInt(input.nextLine());
        Designer d = new Designer(nama3, gaji3, proyek);

        System.out.println("\n=== Data Senior Programmer ===");
        System.out.print("Nama       : ");
        String nama4 = input.nextLine();
        System.out.print("Gaji pokok : ");
        double gaji4 = Double.parseDouble(input.nextLine());
        System.out.print("Bonus      : ");
        double bonus4 = Double.parseDouble(input.nextLine());
        SeniorProgrammer sp = new SeniorProgrammer(nama4, gaji4, bonus4);

        System.out.println("\n===== HASIL =====");
        m.tampilkanInfo();
        m.rapat();
        System.out.println();

        p.tampilkanInfo();
        p.coding();
        System.out.println();

        d.tampilkanInfo();
        d.mendesain();
        System.out.println();

        sp.tampilkanInfo();
        sp.coding();            // diwarisi dari Programmer
        sp.membimbingJunior();

        input.close();
    }
}
