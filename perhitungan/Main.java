import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Penjuamlahan");
    System.out.print("Masukkan angka pertama: ");
    int angka1 = scanner.nextInt();
    System.out.print("Masukkan angka kedua: ");
    int angka2 = scanner.nextInt();
    Kalkulator kalkulator = new Kalkulator();
    kalkulator.tambah(angka1, angka2);

    System.out.println("\nPengurangan");
    System.out.print("Masukkan angka pertama: ");
    int angka3 = scanner.nextInt();
    System.out.print("Masukkan angka kedua: ");
    int angka4 = scanner.nextInt();
    kalkulator.kurang(angka3, angka4);

    System.out.println("\nPerkalian");
    System.out.print("Masukkan angka pertama: ");
    int angka5 = scanner.nextInt();
    System.out.print("Masukkan angka kedua: ");
    int angka6 = scanner.nextInt();
    kalkulator.kali(angka5, angka6);

    System.out.println("\nPembagian");
    System.out.print("Masukkan angka pertama: ");
    int angka7 = scanner.nextInt();
    System.out.print("Masukkan angka kedua: ");
    int angka8 = scanner.nextInt();
    kalkulator.bagi(angka7, angka8);
    scanner.close();

    }
}
