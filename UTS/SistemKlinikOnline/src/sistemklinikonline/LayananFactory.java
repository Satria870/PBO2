package sistemklinikonline;
public class LayananFactory {
    public static LayananMedis create(String jenis) {
        if (jenis == null) return null;

        switch (jenis.toLowerCase()) {
            case "1":
            case "pendaftaran":
                return new Pendaftaran();
            case "2":
            case "konsultasi":
                return new KonsultasiUmum();
            case "3":
            case "pengobatan":
                return new Pengobatan();
            case "4":
            case "vaksin":
                return new Vaksinasi();
            case "5":
            case "lab":
                return new CekLaboratorium();
            default:
                return null;
        }
    }
}