package sistemklinikonline;
import java.util.Scanner;
public class Vaksinasi implements LayananMedis{
    @Override
    public void prosesLayanan() {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Pilih Jenis Vaksin yang Tersedia:");
        System.out.println("1. Vaksin Influenza (Dewasa)");
        System.out.println("2. Imunisasi Dasar Anak (BCG, Polio, DPT)");
        System.out.println("3. Vaksin Hepatitis B");
        System.out.println("4. Vaksin Tifus (Typhoid)");
        System.out.println("5. Vaksin Anti Rabies (VAR)"); // Penambahan baru
        System.out.print("Pilihan (1-5): ");
        String pilihan = sc.nextLine();

        String namaVaksin;
        String instruksiTambahan = "Silakan menunggu di ruang observasi selama 15 menit.";

        switch (pilihan) {
            case "1": namaVaksin = "Influenza"; break;
            case "2": namaVaksin = "Imunisasi Dasar Anak"; break;
            case "3": namaVaksin = "Hepatitis B"; break;
            case "4": namaVaksin = "Tifus (Typhoid)"; break;
            case "5": 
                namaVaksin = "Anti Rabies (VAR)"; 
                instruksiTambahan = "Mohon pastikan luka gigitan sudah dicuci dengan sabun di air mengalir sebelum penyuntikan.";
                break;
            default: namaVaksin = "Vaksin Umum"; break;
        }

        System.out.println("\n[PROSES VAKSINASI]");
        System.out.println("Hasil: Permintaan vaksin " + namaVaksin + " telah diverifikasi.");
        System.out.println("Instruksi: " + instruksiTambahan);
    }
}
