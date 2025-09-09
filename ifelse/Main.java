import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Masukkan nilai untuk dicek: ");
    int nilai = scanner.nextInt();
    CekNilai cekNilai = new CekNilai();
    cekNilai.cek(nilai);
    scanner.close();
    }
}
