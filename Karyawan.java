// Class Karyawan merupakan turunan dari Anggota
public class Karyawan extends Anggota {

    public Karyawan(String id, String nama) {

        // Memanggil constructor parent
        super(id, nama, "Karyawan");

    }

}