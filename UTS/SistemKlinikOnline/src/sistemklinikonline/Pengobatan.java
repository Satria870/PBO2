package sistemklinikonline;
import java.util.Scanner;
public class Pengobatan implements LayananMedis {
    @Override
    public void prosesLayanan() {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Pilih Layanan Farmasi/Pengobatan:");
        System.out.println("1. Tebus Resep Dokter (Obat Jadi)");
        System.out.println("2. Tebus Resep Dokter (Obat Racikan)");
        System.out.println("3. Pembelian Alat Kesehatan (Kasa, Antiseptik, dll)");
        System.out.print("Pilihan (1-3): ");
        String pilihan = sc.nextLine();

        System.out.println("\nPilih Metode Pengambilan:");
        System.out.println("a. Ambil Mandiri di Apotek Klinik");
        System.out.println("b. Kirim via Kurir Farmasi (Layanan Home Delivery)");
        System.out.print("Pilihan (a/b): ");
        String metode = sc.nextLine();

        String statusMetode = metode.equalsIgnoreCase("b") ? "Dikirim via Kurir" : "Ambil di Loket";

        System.out.println("\n[PROSES PENGOBATAN & FARMASI]");
        System.out.println("Status: Pesanan sedang disiapkan oleh Apoteker.");
        System.out.println("Metode: " + statusMetode);
        System.out.println("Pesan: Mohon periksa kembali label dosis pada kemasan obat Anda.");
    }
}
