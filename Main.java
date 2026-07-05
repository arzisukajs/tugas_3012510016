// Mengimpor library List dan ArrayList
import java.util.*;

public class Main {

    public static void main(String[] args) {

        // Membuat List untuk menyimpan objek anggota
        List<Anggota> daftar = new ArrayList<>();

        // Membuat objek Mahasiswa
        daftar.add(new Mahasiswa("M001", "Naufal Zaidan Arzi"));

        // Membuat objek Dosen
        daftar.add(new Dosen("D001", "Pak Rangga"));

        // Membuat objek Karyawan
        daftar.add(new Karyawan("K001", "Bu Rina"));

        // Memanggil method untuk menyimpan semua data ke file txt
        FileManager.simpanAnggota(daftar);

        System.out.println();

        System.out.println("===== DATA DARI FILE =====");

        // Membaca kembali isi file
        List<Anggota> hasil = FileManager.bacaAnggota();

        // Menampilkan seluruh data yang sudah dibaca
        for (Anggota a : hasil) {

            System.out.println(a);

            System.out.println("-----------------------");

        }

    }

}