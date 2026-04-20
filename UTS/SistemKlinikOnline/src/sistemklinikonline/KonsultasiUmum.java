package sistemklinikonline;
import java.util.Scanner;
public class KonsultasiUmum implements LayananMedis {
    @Override
    public void prosesLayanan() {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Pilih Metode Konsultasi:");
        System.out.println("1. Video Call (Live)");
        System.out.println("2. Chat Dokter (Teks & Foto)");
        System.out.println("3. Booking Jadwal Tatap Muka di Klinik");
        System.out.print("Pilihan (1-3): ");
        String pilihan = sc.nextLine();

        String detail;
        switch (pilihan) {
            case "1": 
                detail = "Link video call telah dikirim ke WhatsApp Anda. Dokter akan masuk dalam 5 menit."; 
                break;
            case "2": 
                detail = "Ruang chat aktif selama 24 jam ke depan. Silakan unggah foto keluhan jika ada."; 
                break;
            case "3": 
                detail = "Reservasi berhasil. Silakan datang ke klinik 15 menit sebelum jadwal."; 
                break;
            default: 
                detail = "Metode konsultasi standar telah dipilih."; 
                break;
        }

        System.out.println("\n[PROSES KONSULTASI]");
        System.out.println("Status: Permintaan sedang diteruskan ke Dokter Umum.");
        System.out.println("Keterangan: " + detail);
        System.out.println("Pesan: Siapkan catatan riwayat alergi obat Anda untuk diinformasikan ke dokter.");
    }
}
