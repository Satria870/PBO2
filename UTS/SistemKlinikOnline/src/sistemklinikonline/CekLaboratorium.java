package sistemklinikonline;
import java.util.Scanner;
public class CekLaboratorium implements LayananMedis{
    @Override
    public void prosesLayanan() {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Pilih Jenis Pemeriksaan Laboratorium:");
        System.out.println("1. Cek Darah Rutin (Gula, Kolesterol, Asam Urat)");
        System.out.println("2. Cek Kehamilan (Tes Urin & USG Dasar)");
        System.out.println("3. Tes Swab Antigen/PCR");
        System.out.println("4. Rujukan Rontgen (Ke RS Mitra)");
        System.out.print("Pilihan (1-4): ");
        String pilihan = sc.nextLine();

        String jenisPemeriksaan;
        switch (pilihan) {
            case "1": jenisPemeriksaan = "Cek Darah Rutin"; break;
            case "2": jenisPemeriksaan = "Cek Kehamilan"; break;
            case "3": jenisPemeriksaan = "Tes Swab"; break;
            case "4": jenisPemeriksaan = "Rujukan Radiologi"; break;
            default: jenisPemeriksaan = "Pemeriksaan Lab Umum"; break;
        }

        System.out.println("\n[PROSES LABORATORIUM]");
        System.out.println("Hasil: Permintaan " + jenisPemeriksaan + " telah terdaftar.");
        System.out.println("Instruksi: Silakan menuju ruang sampling Lab.");
    }
}