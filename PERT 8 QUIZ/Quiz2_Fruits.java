import java.util.Scanner;

class Fruits {
    String nama;
    String warna;
    int berat; // dalam gram

    Fruits(String nama, String warna, int berat) {
        this.nama = nama;
        this.warna = warna;
        this.berat = berat;
    }

    void tampilkanInfo() {
        System.out.println("Buah  : " + nama);
        System.out.println("Warna : " + warna);
        System.out.println("Berat : " + berat + " gram");
    }

    void makan() {
        System.out.println(nama + " dimakan.");
    }
}

class Apple extends Fruits {
    Apple(String nama, String warna, int berat) {
        super(nama, warna, berat);
    }

    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Rasa  : Manis segar");
    }
}

class Banana extends Fruits {
    Banana(String nama, String warna, int berat) {
        super(nama, warna, berat);
    }

    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Rasa  : Manis lembut");
    }

    void kupasKulit() {
        System.out.println("Kulit pisang dikupas.");
    }
}

class Orange extends Fruits {
    Orange(String nama, String warna, int berat) {
        super(nama, warna, berat);
    }

    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Rasa  : Manis asam");
    }

    void peras() {
        System.out.println("Jeruk diperas menjadi jus.");
    }
}

// Multilevel: GreenApple -> Apple -> Fruits
class GreenApple extends Apple {
    GreenApple(String nama, String warna, int berat) {
        super(nama, warna, berat);
    }

    @Override
    void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Catatan: rasanya lebih asam");
    }
}

public class Quiz2_Fruits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Data Apple ===");
        System.out.print("Nama  : ");
        String nama1 = input.nextLine();
        System.out.print("Warna : ");
        String warna1 = input.nextLine();
        System.out.print("Berat (gram) : ");
        int berat1 = Integer.parseInt(input.nextLine());
        Apple apel = new Apple(nama1, warna1, berat1);

        System.out.println("\n=== Data Banana ===");
        System.out.print("Nama  : ");
        String nama2 = input.nextLine();
        System.out.print("Warna : ");
        String warna2 = input.nextLine();
        System.out.print("Berat (gram) : ");
        int berat2 = Integer.parseInt(input.nextLine());
        Banana pisang = new Banana(nama2, warna2, berat2);

        System.out.println("\n=== Data Orange ===");
        System.out.print("Nama  : ");
        String nama3 = input.nextLine();
        System.out.print("Warna : ");
        String warna3 = input.nextLine();
        System.out.print("Berat (gram) : ");
        int berat3 = Integer.parseInt(input.nextLine());
        Orange jeruk = new Orange(nama3, warna3, berat3);

        System.out.println("\n=== Data Green Apple ===");
        System.out.print("Nama  : ");
        String nama4 = input.nextLine();
        System.out.print("Warna : ");
        String warna4 = input.nextLine();
        System.out.print("Berat (gram) : ");
        int berat4 = Integer.parseInt(input.nextLine());
        GreenApple apelHijau = new GreenApple(nama4, warna4, berat4);

        System.out.println("\n===== HASIL =====");
        apel.tampilkanInfo();
        apel.makan();
        System.out.println();

        pisang.tampilkanInfo();
        pisang.kupasKulit();
        System.out.println();

        jeruk.tampilkanInfo();
        jeruk.peras();
        System.out.println();

        apelHijau.tampilkanInfo();
        apelHijau.makan();

        input.close();
    }
}
