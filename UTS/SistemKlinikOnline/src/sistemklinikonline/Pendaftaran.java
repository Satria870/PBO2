package sistemklinikonline;
import java.util.Scanner;
public class Pendaftaran implements LayananMedis {
    @Override
    public void prosesLayanan() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Pilih Poli Tujuan:");
        System.out.println("a. Poli Umum");
        System.out.println("b. Poli Gigi");
        System.out.println("c. Poli Anak");
        System.out.print("Pilihan (a/b/c): ");
        String poli = sc.nextLine();

        String namaPoli;
        switch (poli.toLowerCase()) {
            case "a": namaPoli = "Poli Umum"; break;
            case "b": namaPoli = "Poli Gigi"; break;
            case "c": namaPoli = "Poli Anak"; break;
            default: namaPoli = "Poli Umum (Default)"; break;
        }

        System.out.println("\n[PROSES PENDAFTARAN]");
        System.out.println("Hasil: Berhasil mendaftar di " + namaPoli + ".");
        System.out.println("Silakan ambil nomor antrean Anda di loket pendaftaran.");
        
    }
}
