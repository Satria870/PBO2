package sistemklinikonline;
import java.util.Scanner;
public class SistemKlinikOnline {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEM KLINIK ONLINE ===");
        System.out.println("Pilihan Layanan:");
        System.out.println("1. Pendaftaran\n2. Konsultasi\n3. Pengobatan\n4. Vaksin\n5. Lab");
        System.out.print("\nMasukkan jenis layanan yang dipilih: ");
        
        String input = scanner.nextLine();

        LayananMedis layanan = LayananFactory.create(input);

        if (layanan != null) {
            System.out.println("-------------------------------------------");
            layanan.prosesLayanan();
            System.out.println("-------------------------------------------");
        } else {
            System.out.println("Peringatan: Layanan '" + input + "' tidak ditemukan.");
        }

        scanner.close();
        System.out.println("Terima kasih telah menggunakan Sistem Klinik Online.");
    }
}