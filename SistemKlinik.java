import java.util.*;
import java.text.SimpleDateFormat;

// [Poin B] Implementasi Interface
public class SistemKlinik implements OperasiData {
    static Scanner scanner = new Scanner(System.in);
    // [Poin G] Collection Framework
    static ArrayList<Dokter> listDokter = new ArrayList<>();

    public static void main(String[] args) {
        SistemKlinik app = new SistemKlinik();
        listDokter.add(new Dokter("Dr. Budi (Umum)", "D01", 100000));
        listDokter.add(new Dokter("Dr. Siti (Gigi)", "D02", 150000));

        boolean running = true;
        // [Poin D] Perulangan (Looping)
        while (running) {
            System.out.println("\n=== KLINIK GAJAH MADA ===");
            System.out.println("1. Tambah Pasien\n2. Lihat Data\n3. Update Keluhan\n4. Hapus Pasien\n5. Hitung Biaya\n0. Keluar");
            System.out.print("Pilih: ");
            
            // [Poin F] Exception Handling
            try {
                int menu = Integer.parseInt(scanner.nextLine());
                // [Poin D] Percabangan
                switch (menu) {
                    case 1: app.tambahData(); break;
                    case 2: app.tampilkanData(); break;
                    case 3: app.ubahData(); break;
                    case 4: app.hapusData(); break;
                    case 5: app.hitungBiaya(); break;
                    case 0: running = false; break;
                    default: System.out.println("Menu salah.");
                }
            } catch (Exception e) {
                System.out.println("[ERROR] Input harus angka!");
            }
        }
    }

    @Override
    public void tambahData() {
        try {
            System.out.print("ID: "); String id = scanner.nextLine();
            System.out.print("Nama: "); String nama = scanner.nextLine();
            System.out.print("Tgl Lahir (yyyy-MM-dd): "); 
            Date tgl = new SimpleDateFormat("yyyy-MM-dd").parse(scanner.nextLine());
            System.out.print("Keluhan: "); String keluhan = scanner.nextLine();
            DatabaseHelper.createPasien(new Pasien(nama, id, tgl, keluhan));
        } catch (Exception e) { System.out.println("[ERROR] Format tanggal salah."); }
    }

    @Override
    public void tampilkanData() {
        ArrayList<Pasien> data = DatabaseHelper.readAllPasien();
        if (data.isEmpty()) System.out.println("Data kosong.");
        else for (Pasien p : data) System.out.println(p.getInfoLengkap());
    }

    @Override
    public void ubahData() {
        System.out.print("ID Pasien: "); String id = scanner.nextLine();
        System.out.print("Keluhan Baru: "); String keluhan = scanner.nextLine();
        DatabaseHelper.updatePasien(id, keluhan);
    }

    @Override
    public void hapusData() {
        System.out.print("ID Pasien: "); String id = scanner.nextLine();
        DatabaseHelper.deletePasien(id);
    }

    public void hitungBiaya() {
        System.out.println("Pilih Dokter:");
        for(int i=0; i<listDokter.size(); i++) 
            System.out.println((i+1) + ". " + listDokter.get(i).getNama() + " - Rp" + listDokter.get(i).getTarif());
        
        try {
            int idx = Integer.parseInt(scanner.nextLine()) - 1;
            System.out.print("Biaya Obat: ");
            double obat = Double.parseDouble(scanner.nextLine());
            // [Poin D] Perhitungan Matematika
            double total = listDokter.get(idx).getTarif() + obat;
            System.out.println("Total Bayar: Rp" + total);
        } catch (Exception e) { System.out.println("[ERROR] Input salah."); }
    }
}