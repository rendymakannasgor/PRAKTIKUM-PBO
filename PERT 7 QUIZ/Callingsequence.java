public class Callingsequence {
    public static void main(String[] args) {
        System.out.println("1. main dimulai");

        int hasil = hitung(5);

        System.out.println("5. main menerima hasil = " + hasil);
    }

    static int hitung(int x) {
        System.out.println("2. hitung() dijalankan, x = " + x);

        int y = kaliDua(x);

        System.out.println("4. hitung() selesai");
        return y;
    }

    static int kaliDua(int a) {
        System.out.println("3. kaliDua() dijalankan");
        return a * 2;
    }
}