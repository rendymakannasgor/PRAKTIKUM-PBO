public class Referencevariables {
    public static void main(String[] args) {
        int[] data = {1, 2, 3};
        System.out.println("Sebelum method: " + data[0]);

        ubahData(data);

        System.out.println("Sesudah method: " + data[0]);
    }

    static void ubahData(int[] arr) {
        arr[0] = 99;
        System.out.println("Di dalam method: " + arr[0]);
    }
}