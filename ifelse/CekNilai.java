public class CekNilai {
    void cek(int nilai) {
        if (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid, Harap masukkan nilai antara 0 sampai 100");
            return;
        }
        
        if (nilai >= 60) {
            System.out.println("Lulus");
        } else {
            System.out.println("Tidak Lulus");
        }

        if (nilai >= 85) {
            System.out.println("Dengan Grade A");
        } else if (nilai >= 70) {
            System.out.println("Dengan Grade B");
        } else if (nilai >= 60) {
            System.out.println("Dengan Grade C");
        } else if (nilai >= 50) {
            System.out.println("Dengan Grade D");
        } else {
            System.out.println("Dengan Grade E");
        }
    
    }
}
