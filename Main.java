import java.util.Scanner;

/**
 * Main class: titik awal program pengelolaan data mahasiswa.
 * Class ini terpisah dari class Mahasiswa sesuai prinsip OOP.
 */
public class Main {

    /**
     * Mencari mahasiswa di array berdasarkan NIM.
     * Mengembalikan objek Mahasiswa jika ketemu, null jika tidak.
     */
    static Mahasiswa cariByNim(Mahasiswa[] daftar, String nim) {
        for (Mahasiswa m : daftar) {
            if (m.getNim().equals(nim)) {
                return m;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        // Soal 1: membuat 5 objek mahasiswa dan menyimpannya di array
        Mahasiswa[] daftar = new Mahasiswa[5];
        daftar[0] = new Mahasiswa("Andi Pratama", "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi Santoso", "2440002", "Sistem Informasi", 3.40);
        daftar[2] = new Mahasiswa("Citra Lestari", "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri", 3.00);
        daftar[4] = new Mahasiswa("Bulan Suci", "2440005", "Akuntansi", 2.85);

        // Menampilkan seluruh data mahasiswa dengan loop
        System.out.println("=== Data Mahasiswa ===");
        for (Mahasiswa m : daftar) {
            m.tampilkanInfo();
            System.out.println();
        }

        // Soal 2: update IPK berdasarkan input pengguna (Scanner)
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nim = input.nextLine().trim();
        Mahasiswa target = cariByNim(daftar, nim);

        if (target == null) {
            System.out.println("Mahasiswa dengan NIM " + nim + " tidak ditemukan.");
        } else {
            System.out.print("Masukkan IPK baru: ");
            String teks = input.nextLine().trim().replace(',', '.'); // terima 3.25 atau 3,25
            try {
                double ipkBaru = Double.parseDouble(teks);
                if (target.updateIpk(ipkBaru)) {
                    System.out.println("Data berhasil diperbarui!");
                    System.out.println();
                    System.out.println("=== Data Mahasiswa ===");
                    target.tampilkanInfoDenganStatus();
                } else {
                    System.out.println("IPK harus di antara 0.00 dan 4.00. Data tidak diubah.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input IPK bukan angka. Data tidak diubah.");
            }
        }

        // Soal 3: menampilkan predikat akademik seluruh mahasiswa
        System.out.println();
        System.out.println("=== Data Mahasiswa dan Predikat Akademik ===");
        for (Mahasiswa m : daftar) {
            m.tampilkanInfoLengkap();
            System.out.println();
        }

        input.close();
    }
}
