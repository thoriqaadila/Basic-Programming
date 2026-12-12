import java.util.Scanner;

public class Pegawai_19 {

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
