import java.util.Scanner;

public class NilaiMhs19 {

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
