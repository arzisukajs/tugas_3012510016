// Class Mahasiswa merupakan turunan dari class Anggota
public class Mahasiswa extends Anggota {

    // Constructor Mahasiswa
    public Mahasiswa(String id, String nama) {

        // Memanggil constructor milik class Anggota
        // Jenis otomatis diisi "Mahasiswa"
        super(id, nama, "Mahasiswa");

    }

}