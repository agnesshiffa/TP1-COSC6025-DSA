import java.util.Locale;

/**
 * Class Mahasiswa merepresentasikan satu data mahasiswa.
 * Semua atribut dibuat private (enkapsulasi), sehingga hanya bisa
 * diakses dan diubah lewat method public yang disediakan.
 */
public class Mahasiswa {
    // Atribut private: tidak bisa diakses langsung dari luar class
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    /**
     * Constructor untuk menginisialisasi data mahasiswa saat objek dibuat.
     * IPK di-set lewat setter agar validasinya tetap berlaku.
     */
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama = nama;
        this.nim = nim;
        this.jurusan = jurusan;
        setIpk(ipk);
    }

    // ===== Getter =====
    public String getNama() {
        return nama;
    }

    public String getNim() {
        return nim;
    }

    public String getJurusan() {
        return jurusan;
    }

    public double getIpk() {
        return ipk;
    }

    /**
     * Setter IPK dengan validasi: IPK hanya boleh di rentang 0.00 - 4.00.
     * Mengembalikan true jika berhasil, false jika nilai tidak valid.
     */
    public boolean setIpk(double ipk) {
        if (ipk < 0.0 || ipk > 4.0) {
            return false;
        }
        this.ipk = ipk;
        return true;
    }

    /**
     * Memperbarui IPK mahasiswa. Method ini memakai setter,
     * jadi aturan validasi IPK tetap dijaga di satu tempat.
     */
    public boolean updateIpk(double ipkBaru) {
        return setIpk(ipkBaru);
    }

    /**
     * Menentukan status kelulusan:
     * IPK >= 3.00 -> Lulus, IPK < 3.00 -> Belum Lulus
     */
    public String cekKelulusan() {
        return (ipk >= 3.00) ? "Lulus" : "Belum Lulus";
    }

    /**
     * Menentukan predikat akademik berdasarkan rentang IPK.
     */
    public String hitungPredikat() {
        if (ipk >= 3.75) {
            return "Dengan Pujian";
        } else if (ipk >= 3.50) {
            return "Sangat Memuaskan";
        } else if (ipk >= 3.00) {
            return "Memuaskan";
        } else {
            return "Perlu Perbaikan";
        }
    }

    /**
     * Menampilkan data dasar mahasiswa (Soal 1).
     */
    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("NIM: " + nim);
        System.out.println("Jurusan: " + jurusan);
        System.out.printf(Locale.US, "IPK: %.2f%n", ipk); // pakai titik desimal
    }

    /**
     * Menampilkan data mahasiswa beserta status kelulusan (Soal 2).
     */
    public void tampilkanInfoDenganStatus() {
        tampilkanInfo();
        System.out.println("Status: " + cekKelulusan());
    }

    /**
     * Menampilkan data lengkap: data dasar, status, dan predikat (Soal 3).
     */
    public void tampilkanInfoLengkap() {
        tampilkanInfoDenganStatus();
        System.out.println("Predikat: " + hitungPredikat());
    }
}