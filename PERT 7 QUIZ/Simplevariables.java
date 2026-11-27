public class Simplevariables {
    public static void main(String[] args) {
        int angka = 10;
        System.out.println("Sebelum method: " + angka);

        tambahLima(angka);

        System.out.println("Sesudah method: " + angka);
    }

    static void tambahLima(int x) {
        x = x + 5;
        System.out.println("Di dalam method: " + x);
    }
}