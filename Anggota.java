// Class induk (parent) yang menjadi dasar semua jenis anggota
public class Anggota {

    // Menyimpan ID anggota
    protected String id;

    // Menyimpan nama anggota
    protected String nama;

    // Menyimpan jenis anggota (Mahasiswa/Dosen/Karyawan)
    protected String jenis;

    // Constructor untuk mengisi data anggota saat objek dibuat
    public Anggota(String id, String nama, String jenis) {
        this.id = id;
        this.nama = nama;
        this.jenis = jenis;
    }

    // Mengambil nilai ID
    public String getId() {
        return id;
    }

    // Mengambil nama anggota
    public String getNama() {
        return nama;
    }

    // Mengambil jenis anggota
    public String getJenis() {
        return jenis;
    }

    // Method ini otomatis dipanggil saat objek dicetak menggunakan System.out.println()
    @Override
    public String toString() {

        return "ID : " + id +
                "\nNama : " + nama +
                "\nJenis : " + jenis;
    }
}