import java.util.Date;
import java.text.SimpleDateFormat;

// [Poin C] Inheritance: Sub Class (Anak)
public class Pasien extends Orang {
    private Date tanggalLahir;
    private String keluhan;

    public Pasien(String nama, String id, Date tanggalLahir, String keluhan) {
        // [Poin E] Manipulasi String: Mengubah nama menjadi huruf besar
        super(nama.toUpperCase(), id); 
        this.tanggalLahir = tanggalLahir;
        this.keluhan = keluhan;
    }

    @Override
    public String getRole() { return "Pasien"; }

    // [Poin E] Manipulasi Date: Format tanggal menjadi String
    public String getInfoLengkap() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy");
        return "ID: " + id + " | Nama: " + nama + " | Lahir: " + sdf.format(tanggalLahir) + " | Keluhan: " + keluhan;
    }

    public String getNama() { return nama; }
    public String getId() { return id; }
    public Date getTanggalLahir() { return tanggalLahir; }
    public String getKeluhan() { return keluhan; }
}