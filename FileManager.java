// Mengimpor library untuk membaca dan menulis file
import java.io.*;

// Mengimpor List dan ArrayList
import java.util.*;

public class FileManager {

    // Nama file yang digunakan untuk menyimpan data
    private static final String FILE = "anggota.txt";

    // ==========================
    // METHOD MENYIMPAN DATA
    // ==========================
    public static void simpanAnggota(List<Anggota> daftar) {

        try {

            // Membuka file untuk ditulis
            // Jika file sudah ada maka isinya akan diganti
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE));

            // Perulangan untuk setiap anggota
            for (Anggota a : daftar) {

                // Menulis data ke file dengan format
                // id,nama,jenis
                bw.write(a.getId() + "," +
                        a.getNama() + "," +
                        a.getJenis());

                // Pindah ke baris berikutnya
                bw.newLine();

            }

            // Menutup file supaya data benar-benar tersimpan
            bw.close();

            System.out.println("Data berhasil disimpan.");

        } catch (IOException e) {

            // Jika terjadi error saat menyimpan
            System.out.println("Gagal menyimpan file.");

        }

    }

    // ==========================
    // METHOD MEMBACA DATA
    // ==========================
    public static List<Anggota> bacaAnggota() {

        // Menyiapkan List kosong
        List<Anggota> daftar = new ArrayList<>();

        try {

            // Membuka file untuk dibaca
            BufferedReader br = new BufferedReader(new FileReader(FILE));

            // Variabel untuk menampung setiap baris
            String baris;

            // Membaca file satu baris demi satu baris
            while ((baris = br.readLine()) != null) {

                // Memisahkan data berdasarkan tanda koma
                String[] data = baris.split(",");

                // Mengambil masing-masing data
                String id = data[0];
                String nama = data[1];
                String jenis = data[2];

                // Mengecek jenis anggota
                if (jenis.equalsIgnoreCase("Mahasiswa")) {

                    // Membuat objek Mahasiswa
                    daftar.add(new Mahasiswa(id, nama));

                } else if (jenis.equalsIgnoreCase("Dosen")) {

                    // Membuat objek Dosen
                    daftar.add(new Dosen(id, nama));

                } else if (jenis.equalsIgnoreCase("Karyawan")) {

                    // Membuat objek Karyawan
                    daftar.add(new Karyawan(id, nama));

                }

            }

            // Menutup file
            br.close();

        } catch (IOException e) {

            // Jika file belum ada
            System.out.println("File belum tersedia.");

        }

        // Mengembalikan isi List
        return daftar;

    }

}