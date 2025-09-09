public class Kalkulator {
    void tambah(int a, int b) {
        int hasil = a + b;
        System.out.println("Hasil penjumlahan: " + a + " + " + b + " = " + hasil);
    }

    void kurang(int a, int b) {
        int hasil = a - b;
        System.out.println("Hasil pengurangan: " + a + " - " + b + " = " + hasil);
    }

    void kali(int a, int b) {
        int hasil = a * b;
        System.out.println("Hasil perkalian: " + a + " x " + b + " = " + hasil);
    }

    void bagi(int a, int b) {
        if (b != 0) {
            int hasil = a / b;
            System.out.println("Hasil pembagian: " + a + " / " + b + " = " + hasil);
        } else {
            System.out.println("Error: Pembagian dengan nol tidak diperbolehkan.");
        }
    }
}

