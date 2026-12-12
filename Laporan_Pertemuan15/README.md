# Laporan Jobsheet Latihan — Pertemuan 15

**Mata Kuliah:** Dasar Pemrograman 2026
**Materi:** Array 1 Dimensi, Array 2 Dimensi, dan Function

> Catatan: `00` pada nama file adalah nomor absen. Ganti dengan nomor absenmu sendiri, dan ganti juga nama `class` di dalam kodenya supaya sama dengan nama file.

---

## 1. Tujuan

- Mahasiswa mampu mereview konsep array 1 dimensi, array 2 dimensi, dan function dalam bahasa Java.
- Mahasiswa mampu memilih struktur array yang tepat (1 dimensi atau 2 dimensi) sesuai kebutuhan studi kasus.
- Mahasiswa mampu memisahkan logika program ke dalam function yang dipanggil dari `main`.

---

## 2. Tugas 1 — Evaluasi Kecepatan Internet Satu Pelanggan

Program menyimpan 5 hasil uji kecepatan (Mbps) ke dalam **array 1 dimensi** berukuran 5. Nilai 0 berarti uji gagal.

- `hitungRataRata(double[] hasilUji, int jumlahGagal)` → menghitung rata-rata dari uji yang berhasil saja. Jika semua uji gagal, hasilnya 0.
- `tentukanStatus(double rataRata)` → mengembalikan **LAYAK** jika rata-rata ≥ 20, selain itu **TIDAK LAYAK**.

Uji yang gagal bernilai 0, jadi tidak menambah total. Karena itu total cukup dibagi jumlah uji yang berhasil.

### Source Code — `Internet00.java`

```java
import java.util.Scanner;

public class Internet00 {

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }

    public static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int jumlahGagal = 0;

        System.out.println("=== Evaluasi Kecepatan Internet ===");
        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        double rataRata = hitungRataRata(hasilUji, jumlahGagal);
        String status = tentukanStatus(rataRata);

        System.out.println("-----------------------------------");
        System.out.println("Jumlah uji gagal       : " + jumlahGagal);
        System.out.printf("Rata-rata uji berhasil : %.2f Mbps%n", rataRata);
        System.out.println("Status                 : " + status);
    }
}
```

### Output

**Percobaan 1** (data sesuai contoh jobsheet: 25, 0, 30, 20, 0)

![Output Tugas 1 - LAYAK](img/tugas1_output_layak.png)

**Percobaan 2** (10, 0, 15, 12, 0)

![Output Tugas 1 - TIDAK LAYAK](img/tugas1_output_tidak_layak.png)

Hasil percobaan 1 sama dengan contoh di jobsheet: uji gagal = 2, rata-rata = (25+30+20)/3 = 25.0, status LAYAK.

---

## 3. Tugas 2 — Rekap Jam Kerja Beberapa Pegawai

Jumlah pegawai diinput di awal, lalu data jam kerja disimpan di **array 2 dimensi** `int[jumlahPegawai][5]`:

- **baris** = pegawai
- **kolom** = hari ke-1 sampai ke-5

Nama pegawai disimpan di array 1 dimensi `String[]` dengan indeks yang sama dengan baris.

- Jam kerja harus 0–12. Jika tidak valid, muncul pesan `Jam tidak valid, ulangi!` dan input hari yang sama diulang.
- `cariJamTerbanyak(int[] jamKerja)` → menerima **satu baris** (jam kerja satu pegawai) dan mengembalikan jam terbanyak.
- `tentukanStatusLembur(int totalJam)` → **LEMBUR** jika total > 40, selain itu **TIDAK LEMBUR**.
- Di akhir, program menjumlahkan **per kolom** (per hari) dan mencari hari dengan total tertinggi.

### Source Code — `Pegawai_00.java`

```java
import java.util.Scanner;

public class Pegawai_00 {

    public static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > terbanyak) {
                terbanyak = jamKerja[i];
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        // Input data tiap pegawai
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jamKerja[i][j] = sc.nextInt();
                while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();
                }
            }
            sc.nextLine();
        }

        // Hasil tiap pegawai
        System.out.println("\n=== Hasil Rekap Per Pegawai ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int total = 0;
            for (int j = 0; j < 5; j++) {
                total += jamKerja[i][j];
            }
            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(total);

            System.out.println(nama[i] + ": total " + total + ", terbanyak "
                    + terbanyak + ", " + status);
        }

        // Total per hari dan hari tertinggi
        System.out.println("\n=== Total Jam Kerja Per Hari ===");
        int hariTertinggi = 0;
        int totalTertinggi = -1;
        for (int j = 0; j < 5; j++) {
            int totalHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalHari += jamKerja[i][j];
            }
            System.out.println("Hari " + (j + 1) + ": " + totalHari + " jam");
            if (totalHari > totalTertinggi) {
                totalTertinggi = totalHari;
                hariTertinggi = j + 1;
            }
        }
        System.out.println("Hari dengan total jam kerja tertinggi: hari "
                + hariTertinggi + " (" + totalTertinggi + " jam)");
    }
}
```

### Output

Data sesuai contoh jobsheet (Sari dan Joko). Pada hari 3, Sari sengaja diisi 13 dulu untuk mencoba validasi.

![Output Tugas 2](img/tugas2_output.png)

Hasilnya sama dengan contoh jobsheet: Sari total 44 (LEMBUR), Joko total 37 (TIDAK LEMBUR), total per hari 15, 17, 18, 14, 17, dan hari tertinggi adalah hari 3.

---

## 4. Tugas 3 — Rekap Nilai Mahasiswa Menggunakan Function

Jumlah mahasiswa tidak ditentukan di awal, jadi program memakai perulangan **do-while**. Setelah tiap mahasiswa, program bertanya `Tambah mahasiswa? (y/t):`.

- Semua nilai (Kuis, UTS, UAS, dan 5 Tugas) harus 0–100. Validasinya dibuat di function bantu `inputNilai` supaya kode tidak ditulis berulang-ulang.
- 5 nilai tugas disimpan di **array 1 dimensi** `double[5]`, lalu dihitung rata-ratanya.
- `hitungNilaiAkhir(kuis, uts, uas, rataTugas)` → NA = 35% Kuis + 15% UTS + 30% UAS + 20% rata-rata Tugas.
- `tentukanStatus(double na)` → **LULUS** jika NA > 50, selain itu **TIDAK LULUS**.
- Di akhir, ditampilkan jumlah mahasiswa, jumlah lulus, dan jumlah tidak lulus.

### Source Code — `NilaiMhs00.java`

```java
import java.util.Scanner;

public class NilaiMhs00 {

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    // Input nilai 0-100, diulang sampai valid
    public static double inputNilai(Scanner sc, String label) {
        System.out.print(label);
        double nilai = sc.nextDouble();
        while (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid, ulangi!");
            System.out.print(label);
            nilai = sc.nextDouble();
        }
        return nilai;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        String tambah;

        do {
            System.out.println("\nMahasiswa ke-" + (jumlahMhs + 1));
            System.out.print("Nama : ");
            String nama = sc.nextLine();

            double kuis = inputNilai(sc, "Nilai Kuis : ");
            double uts = inputNilai(sc, "Nilai UTS  : ");
            double uas = inputNilai(sc, "Nilai UAS  : ");

            double[] tugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                tugas[i] = inputNilai(sc, "Nilai Tugas " + (i + 1) + " : ");
                totalTugas += tugas[i];
            }
            double rataTugas = totalTugas / tugas.length;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.printf("Rata-rata Tugas : %.2f%n", rataTugas);
            System.out.printf("Nilai Akhir     : %.2f%n", na);
            System.out.println("Status          : " + status);

            jumlahMhs++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            sc.nextLine();
            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = sc.nextLine();
        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\n=== Rekap Kelas ===");
        System.out.println("Jumlah mahasiswa   : " + jumlahMhs);
        System.out.println("Jumlah lulus       : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus : " + jumlahTidakLulus);
    }
}
```

### Output

Dua mahasiswa diinput. Pada Andi, Tugas 2 sengaja diisi 120 dulu untuk mencoba validasi.

![Output Tugas 3](img/tugas3_output.png)

Cek hitungan Andi: 0.35×80 + 0.15×75 + 0.30×85 + 0.20×80 = 28 + 11.25 + 25.5 + 16 = **80.75** → LULUS.
