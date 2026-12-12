# Laporan Praktikum Jobsheet 9 — Array 1 Dimensi

| | |
|---|---|
| **Mata Kuliah** | Dasar Pemrograman 2026 |
| **Nama** | M Thoriq Aadila Diemietriech |
| **No. Absen** | 20 |
| **Program Studi** | D4 Teknik Informatika, Semester 1 |
| **Topik** | Array 1 Dimensi (Lab Sheet 9) |

Semua program ditulis di Visual Studio Code, di-compile dengan `javac NamaFile.java` dan dijalankan dengan `java NamaFile`. Source code lengkap ada di folder `src/` dan gambar output ada di folder `img/`.

---

## Percobaan 1 — Deklarasi, Inisialisasi, Pengisian, dan Penampilan Elemen Array

**File:** `NumberArray20.java`

```java
import java.util.Arrays;

public class NumberArray20 {
    public static void main(String[] args) {
        int[] numbers = new int[4];

        numbers[0] = 5;
        numbers[1] = 13;
        numbers[2] = -7;
        numbers[3] = 17;

        // for loop
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        // foreach loop
        for (int number : numbers) {
            System.out.println(number);
        }

        // Arrays.toString()
        System.out.println(Arrays.toString(numbers));
    }
}
```

**Output:**

![Output NumberArray20](img/exp1_output.png)

### Pertanyaan Percobaan 1

**1. Jika elemen array `numbers` diubah menjadi 5.0, 12867, 7.5, 2000000, apa yang terjadi? Mengapa?**

Program gagal di-compile (compile error), karena `5.0` dan `7.5` bertipe `double` sedangkan array `numbers` bertipe `int[]`. Java tidak mau mengubah `double` menjadi `int` secara otomatis, sebab bagian desimalnya akan hilang (*possible lossy conversion*). Nilai `12867` dan `2000000` tidak bermasalah karena masih berada dalam jangkauan `int`.

**File:** `NumberArray20Q1Error.java`

![Compile error](img/exp1_q1_error.png)

Solusinya adalah mengubah tipe array menjadi `double[]` (file `NumberArray20Q1Fix.java`). Semua nilai kini bisa disimpan, dan `12867` serta `2000000` ditampilkan sebagai `12867.0` dan `2000000.0`.

![Output setelah array diubah ke double](img/exp1_q1_double.png)

**2. Ubah program agar array diinisialisasi bersamaan dengan deklarasinya.**

**File:** `NumberArray20Q2.java`

```java
import java.util.Arrays;

public class NumberArray20Q2 {
    public static void main(String[] args) {
        // Deklarasi sekaligus inisialisasi (tanpa new int[4])
        int[] numbers = {5, 13, -7, 17};

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i]);
        }

        for (int number : numbers) {
            System.out.println(number);
        }

        System.out.println(Arrays.toString(numbers));
    }
}
```

![Output NumberArray20Q2](img/exp1_q2_output.png)

Ukuran array otomatis mengikuti jumlah nilai di dalam `{ }`, yaitu 4 elemen. Hasilnya sama persis dengan program awal.

**3. Ubah statement tampilan di langkah 4. Apa outputnya? Jelaskan maksud statement tersebut.**

**File:** `NumberArray20Q3.java`

```java
public class NumberArray20Q3 {
    public static void main(String[] args) {
        int[] numbers = {5, 13, -7, 17};

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("numbers[" + i + "] = " + numbers[i] + ", doubled = " + (numbers[i] * 2));
        }
    }
}
```

![Output NumberArray20Q3](img/exp1_q3_output.png)

Penjelasan: setiap iterasi mencetak indeks, nilai elemen, lalu hasil kali elemen tersebut dengan 2. Bagian `(numbers[i] * 2)` diberi tanda kurung agar dihitung sebagai operasi aritmetika terlebih dahulu, baru hasilnya digabungkan (*concatenate*) ke string. Pada statement ini tanda kurung sebenarnya opsional karena `*` lebih didahulukan daripada `+`, tetapi jika operasinya penjumlahan, misalnya `numbers[i] + 2`, tanda kurung wajib dipakai supaya tidak digabung sebagai teks.

**4. Jika kondisi loop diubah menjadi `i <= 4`, apa outputnya? Mengapa?**

**File:** `NumberArray20Q4.java`

![Output NumberArray20Q4](img/exp1_q4_output.png)

Program tetap berhasil di-compile, tetapi saat dijalankan berhenti dengan `ArrayIndexOutOfBoundsException`. Array memiliki 4 elemen sehingga indeks yang valid hanya 0 sampai 3. Pada iterasi ke-5 (`i = 4`) program mencoba mengakses `numbers[4]` yang tidak ada. Ini adalah *runtime error*, sehingga empat baris pertama sempat tercetak sebelum program berhenti.

**5. Apa perbedaan menampilkan array dengan `for`, `foreach`, dan `Arrays.toString()`? Kapan masing-masing dipakai?**

| Cara | Karakteristik | Dipakai ketika |
|---|---|---|
| `for` biasa | Memiliki indeks `i`, bisa membaca dan mengubah isi array, bisa membandingkan elemen dengan elemen lain (`arr[i]` dan `arr[i+1]`) | Butuh indeks, mengisi/mengubah elemen, atau memproses sebagian rentang elemen |
| `foreach` | Lebih ringkas, tidak menyediakan indeks, tidak bisa dipakai untuk mengubah isi array | Hanya membaca atau menampilkan seluruh elemen |
| `Arrays.toString()` | Satu baris kode, hasil berformat `[a, b, c]`, butuh `import java.util.Arrays` | Menampilkan seluruh isi array dengan cepat, misalnya saat debugging |

---

## Percobaan 2 — Studi Kasus SIAKAD: Input Nilai dan Status Lulus/Gagal

**File:** `ScoreArray20.java`

```java
import java.util.Scanner;

public class ScoreArray20 {
    public static void main(String[] args) {
        int[] finalScores = new int[10];
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < finalScores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            finalScores[i] = input.nextInt();
        }

        for (int i = 0; i < finalScores.length; i++) {
            String status = (finalScores[i] > 70) ? "PASS" : "FAIL";
            System.out.println("Student #" + (i + 1) + ": " + finalScores[i] + " (" + status + ")");
        }
    }
}
```

**Output** (input: 85, 60, 72, 90, 45, 78, 66, 95, 50, 71):

![Output ScoreArray20](img/exp2_output.png)

### Pertanyaan Percobaan 2

**1. Apa arti kondisi `i < finalScores.length` pada loop?**

`finalScores.length` bernilai 10 (jumlah elemen array), sehingga loop berjalan selama `i` bernilai 0 sampai 9 dan berhenti saat `i` mencapai 10. Dengan begitu indeks terakhir yang diakses adalah 9, yaitu indeks valid terakhir (`length - 1`). Memakai `.length` juga membuat loop otomatis menyesuaikan jika ukuran array diubah.

**2. Tampilkan hanya nilai mahasiswa yang lulus (> 70). Jelaskan alurnya.**

**File:** `ScoreArray20Q2.java`

```java
import java.util.Scanner;

public class ScoreArray20Q2 {
    public static void main(String[] args) {
        int[] finalScores = new int[10];
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < finalScores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            finalScores[i] = input.nextInt();
        }

        // Hanya tampilkan mahasiswa yang lulus (nilai > 70)
        for (int i = 0; i < finalScores.length; i++) {
            if (finalScores[i] > 70) {
                System.out.println("Student #" + (i + 1) + ": " + finalScores[i] + " (PASS)");
            }
        }
    }
}
```

![Output ScoreArray20Q2](img/exp2_q2_output.png)

Alur program: (1) array berisi 10 elemen dibuat; (2) loop pertama meminta input dan mengisi array; (3) loop kedua menelusuri semua elemen, dan di dalamnya `if (finalScores[i] > 70)` memeriksa tiap nilai; (4) hanya jika kondisi benar, baris mahasiswa dicetak, sedangkan yang gagal dilewati. Nomor mahasiswa tetap memakai `i + 1`, sehingga nomor yang gagal tidak muncul (loncat dari #1 ke #3, dst.).

**3. Ubah loop pada langkah 4 dan 5 menjadi `foreach`. Apakah semua bagian bisa?**

**File:** `ScoreArray20Q3.java`

```java
import java.util.Scanner;

public class ScoreArray20Q3 {
    public static void main(String[] args) {
        int[] finalScores = new int[10];
        Scanner input = new Scanner(System.in);

        // Bagian pengisian TETAP memakai for biasa, karena foreach tidak bisa mengisi elemen
        for (int i = 0; i < finalScores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            finalScores[i] = input.nextInt();
        }

        // Bagian menampilkan BISA diubah ke foreach, nomor mahasiswa dihitung dengan variabel terpisah
        int number = 1;
        for (int score : finalScores) {
            String status = (score > 70) ? "PASS" : "FAIL";
            System.out.println("Student #" + number + ": " + score + " (" + status + ")");
            number++;
        }
    }
}
```

![Output ScoreArray20Q3](img/exp2_q3_output.png)

- **Langkah 4 (pengisian) tidak bisa diubah ke `foreach`.** Variabel `score` pada `foreach` hanyalah salinan nilai elemen. Perintah `score = input.nextInt()` hanya mengubah salinan tersebut, bukan isi array, sehingga seluruh elemen tetap 0. Pengisian butuh indeks (`finalScores[i] = ...`).
- **Langkah 5 (penampilan) bisa diubah ke `foreach`** karena hanya membaca nilai. Konsekuensinya `foreach` tidak punya indeks, jadi nomor mahasiswa harus dihitung dengan variabel penghitung terpisah (`number`).

**4. Tampilkan jumlah mahasiswa lulus dan gagal di akhir program.**

**File:** `ScoreArray20Q4.java`

```java
import java.util.Scanner;

public class ScoreArray20Q4 {
    public static void main(String[] args) {
        int[] finalScores = new int[10];
        Scanner input = new Scanner(System.in);
        int passCount = 0;
        int failCount = 0;

        for (int i = 0; i < finalScores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            finalScores[i] = input.nextInt();
        }

        for (int i = 0; i < finalScores.length; i++) {
            String status;
            if (finalScores[i] > 70) {
                status = "PASS";
                passCount++;
            } else {
                status = "FAIL";
                failCount++;
            }
            System.out.println("Student #" + (i + 1) + ": " + finalScores[i] + " (" + status + ")");
        }

        System.out.println("Students passed: " + passCount);
        System.out.println("Students failed: " + failCount);
    }
}
```

![Output ScoreArray20Q4](img/exp2_q4_output.png)

---

## Percobaan 3 — Operasi Aritmetika pada Array: Total, Rata-rata, Nilai Tertinggi dan Terendah

**File:** `AverageScoreArray20.java`

```java
import java.util.Scanner;

public class AverageScoreArray20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] studentScores = new int[10];
        int total = 0;
        double average;

        for (int i = 0; i < studentScores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            studentScores[i] = input.nextInt();
            total += studentScores[i];
        }

        average = (double) total / studentScores.length;
        System.out.println("Total score: " + total);
        System.out.println("Average: " + average);

        int highest = studentScores[0];
        int lowest = studentScores[0];
        for (int i = 1; i < studentScores.length; i++) {
            if (studentScores[i] > highest) highest = studentScores[i];
            if (studentScores[i] < lowest) lowest = studentScores[i];
        }
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);

        String category;
        if (average >= 85) {
            category = "EXCELLENT";
        } else if (average >= 70) {
            category = "GOOD";
        } else {
            category = "NEEDS IMPROVEMENT";
        }
        System.out.println("Class grade: " + category);
    }
}
```

**Output** (data sama seperti Percobaan 2):

![Output AverageScoreArray20](img/exp3_output.png)

### Pertanyaan Percobaan 3

**1. Tampilkan jumlah mahasiswa yang lulus (> 70).**

**File:** `AverageScoreArray20Q1.java`

```java
import java.util.Scanner;

public class AverageScoreArray20Q1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] studentScores = new int[10];
        int total = 0;
        int passCount = 0;

        for (int i = 0; i < studentScores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            studentScores[i] = input.nextInt();
            total += studentScores[i];
            if (studentScores[i] > 70) {
                passCount++;
            }
        }

        double average = (double) total / studentScores.length;
        System.out.println("Total score: " + total);
        System.out.println("Average: " + average);
        System.out.println("Students passed (> 70): " + passCount);
    }
}
```

![Output AverageScoreArray20Q1](img/exp3_q1_output.png)

**2. Ubah program agar jumlah elemen array diinput oleh pengguna.**

**File:** `AverageScoreArray20Q2.java`

```java
import java.util.Scanner;

public class AverageScoreArray20Q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int n = input.nextInt();

        int[] studentScores = new int[n];
        int total = 0;

        for (int i = 0; i < studentScores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            studentScores[i] = input.nextInt();
            total += studentScores[i];
        }

        double average = (double) total / studentScores.length;
        System.out.println("Total score: " + total);
        System.out.println("Average: " + average);

        int highest = studentScores[0];
        int lowest = studentScores[0];
        for (int i = 1; i < studentScores.length; i++) {
            if (studentScores[i] > highest) highest = studentScores[i];
            if (studentScores[i] < lowest) lowest = studentScores[i];
        }
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
    }
}
```

![Output AverageScoreArray20Q2](img/exp3_q2_output.png)

Ukuran array ditentukan setelah `n` dibaca (`new int[n]`), dan seluruh perhitungan memakai `studentScores.length` bukan angka 10, sehingga total, rata-rata, nilai tertinggi, dan terendah tetap benar untuk berapa pun jumlah datanya.

**3. Mengapa memakai `(double) total / studentScores.length`, bukan `total / studentScores.length`?**

**File:** `AverageScoreArray20Q3.java`

![Output AverageScoreArray20Q3](img/exp3_q3_output.png)

Jika `total` dan `studentScores.length` sama-sama `int`, Java melakukan pembagian bilangan bulat, sehingga bagian desimal dibuang: 712 / 10 menjadi 71 (lalu disimpan sebagai `71.0`). Dengan `(double) total`, `total` diubah ke `double` lebih dulu sehingga pembagiannya menjadi pembagian desimal dan hasilnya `71.2`, yaitu rata-rata yang sebenarnya. Casting harus diletakkan pada `total` (sebelum pembagian); jika ditulis `(double) (total / length)` hasilnya tetap salah karena pembagian bulat sudah terjadi.

---

## Percobaan 4 — Searching dan Sorting Sederhana

### Bagian A — Linear Search

**File:** `ScoreSearch20.java`

```java
public class ScoreSearch20 {
    public static void main(String[] args) {
        int[] scores = {78, 65, 90, 55, 88, 72};
        int key = 90;
        boolean found = false;

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == key) {
                System.out.println("Score " + key + " was found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Score " + key + " was not found.");
        }
    }
}
```

**Output** dengan `key = 90` (ditemukan):

![Output ScoreSearch20 key 90](img/exp4a_found.png)

**Output** dengan `key = 100` (tidak ada di array, file `ScoreSearch20NotFound.java`):

![Output ScoreSearch20 key 100](img/exp4a_notfound.png)

### Bagian B — Bubble Sort

**File:** `ScoreSort20.java`

```java
import java.util.Arrays;

public class ScoreSort20 {
    public static void main(String[] args) {
        int[] scores = {78, 65, 90, 55, 88, 72};

        for (int i = 0; i < scores.length - 1; i++) {
            for (int j = 0; j < scores.length - 1 - i; j++) {
                if (scores[j] > scores[j + 1]) {
                    int temp = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(scores));
    }
}
```

**Output:**

![Output ScoreSort20](img/exp4b_output.png)

### Pertanyaan Percobaan 4

**1. Jelaskan arti `break;` pada kode Bagian A.**

`break;` langsung menghentikan loop begitu nilai yang dicari ditemukan. Elemen sisanya tidak perlu diperiksa lagi sehingga pencarian lebih efisien, dan hanya indeks pertama yang ditemukan yang dilaporkan. Tanpa `break`, loop tetap berjalan sampai elemen terakhir.

**2. Ubah Bagian A agar jumlah elemen, isi array, dan `key` diinput pengguna.**

**File:** `ScoreSearch20Q2.java`

```java
import java.util.Scanner;

public class ScoreSearch20Q2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = input.nextInt();
        int[] scores = new int[n];

        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter scores[" + i + "]: ");
            scores[i] = input.nextInt();
        }

        System.out.print("Enter the score to search (key): ");
        int key = input.nextInt();
        boolean found = false;

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == key) {
                System.out.println("Score " + key + " was found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Score " + key + " was not found.");
        }
    }
}
```

![Output ScoreSearch20Q2](img/exp4_q2_output.png)

**3. Tampilkan pesan "tidak ditemukan" dengan format lebih informatif.**

**File:** `ScoreSearch20Q3.java`

```java
import java.util.Scanner;

public class ScoreSearch20Q3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] scores = {78, 65, 90, 55, 88, 72};

        System.out.print("Enter the score to search (key): ");
        int key = input.nextInt();
        boolean found = false;

        for (int i = 0; i < scores.length; i++) {
            if (scores[i] == key) {
                System.out.println("Score " + key + " was found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("The value you are looking for was not found.");
            System.out.println("Score " + key + " does not exist in the array "
                    + java.util.Arrays.toString(scores) + " (" + scores.length + " elements checked).");
        }
    }
}
```

![Output ScoreSearch20Q3](img/exp4_q3_output.png)

**4. Jelaskan langkah demi langkah cara kerja bubble sort pada data uji.**

Bubble sort membandingkan dua elemen bersebelahan (`scores[j]` dan `scores[j + 1]`) dan menukarnya jika urutannya salah. Setiap putaran luar (*pass*) membawa satu nilai terbesar ke posisi paling kanan, sehingga batas `j` dikurangi `i` (`scores.length - 1 - i`) karena bagian kanan sudah terurut.

Data awal: `[78, 65, 90, 55, 88, 72]`

- **Pass 1:** 78>65 tukar → 78<90 tidak → 90>55 tukar → 90>88 tukar → 90>72 tukar. Hasil: `[65, 78, 55, 88, 72, 90]` (90 sudah di posisi akhir).
- **Pass 2:** 65<78 tidak → 78>55 tukar → 78<88 tidak → 88>72 tukar. Hasil: `[65, 55, 78, 72, 88, 90]`.
- **Pass 3:** 65>55 tukar → 65<78 tidak → 78>72 tukar. Hasil: `[55, 65, 72, 78, 88, 90]`.
- **Pass 4 dan 5:** tidak ada pertukaran lagi, array sudah terurut: `[55, 65, 72, 78, 88, 90]`.

Untuk membuktikannya, dibuat `ScoreSort20Q4.java` yang mencetak isi array setelah tiap pass:

```java
import java.util.Arrays;

public class ScoreSort20Q4 {
    public static void main(String[] args) {
        int[] scores = {78, 65, 90, 55, 88, 72};
        System.out.println("Before : " + Arrays.toString(scores));

        for (int i = 0; i < scores.length - 1; i++) {
            for (int j = 0; j < scores.length - 1 - i; j++) {
                if (scores[j] > scores[j + 1]) {
                    int temp = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = temp;
                }
            }
            System.out.println("Pass " + (i + 1) + " : " + Arrays.toString(scores));
        }
        System.out.println("After  : " + Arrays.toString(scores));
    }
}
```

![Output ScoreSort20Q4](img/exp4_q4_output.png)

**5. Ubah Bagian B agar mengurutkan dari terbesar ke terkecil (descending).**

**File:** `ScoreSort20Q5.java`

```java
import java.util.Arrays;

public class ScoreSort20Q5 {
    public static void main(String[] args) {
        int[] scores = {78, 65, 90, 55, 88, 72};

        for (int i = 0; i < scores.length - 1; i++) {
            for (int j = 0; j < scores.length - 1 - i; j++) {
                // Tanda pembanding dibalik: > menjadi <
                if (scores[j] < scores[j + 1]) {
                    int temp = scores[j];
                    scores[j] = scores[j + 1];
                    scores[j + 1] = temp;
                }
            }
        }
        System.out.println(Arrays.toString(scores));
    }
}
```

![Output ScoreSort20Q5](img/exp4_q5_output.png)

Cukup membalik tanda pembanding dari `>` menjadi `<`, sehingga elemen yang lebih kecil dipindahkan ke kanan.

---

## Tugas 1 — Mengelola Nilai Mahasiswa

Program menerima jumlah nilai, mengisi nilai satu per satu, lalu menampilkan rata-rata, nilai tertinggi, nilai terendah, dan seluruh nilai beserta status PASS/FAIL (lulus jika nilai > 70).

**File:** `ScoreManager20.java`

```java
import java.util.Scanner;

public class ScoreManager20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of student scores: ");
        int n = input.nextInt();

        int[] scores = new int[n];
        int total = 0;

        for (int i = 0; i < scores.length; i++) {
            System.out.print("Enter the score for student #" + (i + 1) + ": ");
            scores[i] = input.nextInt();
            total += scores[i];
        }

        double average = (double) total / scores.length;

        int highest = scores[0];
        int lowest = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > highest) highest = scores[i];
            if (scores[i] < lowest) lowest = scores[i];
        }

        System.out.println();
        System.out.println("===== STUDENT SCORE SUMMARY =====");
        System.out.println("Average       : " + average);
        System.out.println("Highest score : " + highest);
        System.out.println("Lowest score  : " + lowest);
        System.out.println();
        System.out.println("===== SCORE LIST =====");
        for (int i = 0; i < scores.length; i++) {
            String status = (scores[i] > 70) ? "PASS" : "FAIL";
            System.out.println("Student #" + (i + 1) + ": " + scores[i] + " (" + status + ")");
        }
    }
}
```

**Output:**

![Output ScoreManager20](img/tugas1_output.png)

---

## Tugas 2 — Aplikasi Pemesanan Kafe Kampus

Program menampilkan daftar menu, menyediakan fitur pencarian menu (linear search), fitur pemesanan dengan validasi nama menu, menyimpan pesanan dalam array terpisah (`orders`), lalu menampilkan daftar pesanan dan total biaya. Pencarian tidak membedakan huruf besar/kecil (`equalsIgnoreCase`), dan nama menu yang tidak ada akan diminta ulang.

**File:** `CampusCafe20.java`

```java
import java.util.Locale;
import java.util.Scanner;

public class CampusCafe20 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Locale id = Locale.forLanguageTag("id-ID");

        String[] menu = {"Fried Rice", "Fried Noodles", "Toast", "French Fries", "Pulled Tea", "Cappuccino", "Chocolate Ice"};
        int[] prices = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        // ===== Daftar menu =====
        System.out.println("===== CAMPUS CAFE MENU =====");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + String.format("%-14s", menu[i]) + String.format(id, "Rp %,7d", prices[i]));
        }
        System.out.println();

        // ===== Fitur pencarian menu (linear search) =====
        while (true) {
            System.out.print("Search menu (type 'done' to continue): ");
            String keyword = input.nextLine().trim();
            if (keyword.equalsIgnoreCase("done")) {
                break;
            }

            int foundIndex = -1;
            for (int i = 0; i < menu.length; i++) {
                if (menu[i].equalsIgnoreCase(keyword)) {
                    foundIndex = i;
                    break;
                }
            }

            if (foundIndex != -1) {
                System.out.println(menu[foundIndex] + " is available, price: Rp " + String.format(id, "%,d", prices[foundIndex]));
            } else {
                System.out.println("Sorry, \"" + keyword + "\" is not available.");
            }
        }
        System.out.println();

        // ===== Fitur pemesanan =====
        System.out.print("Enter the number of items to order: ");
        int count = Integer.parseInt(input.nextLine().trim());

        String[] orders = new String[count];   // array pesanan (terpisah dari array menu)
        int[] orderPrices = new int[count];
        int total = 0;

        for (int n = 0; n < count; n++) {
            int foundIndex = -1;
            while (foundIndex == -1) {
                System.out.print("Order #" + (n + 1) + " - enter menu name: ");
                String name = input.nextLine().trim();

                for (int i = 0; i < menu.length; i++) {
                    if (menu[i].equalsIgnoreCase(name)) {
                        foundIndex = i;
                        break;
                    }
                }

                if (foundIndex == -1) {
                    System.out.println("Menu \"" + name + "\" is not on the list, please try again.");
                }
            }
            orders[n] = menu[foundIndex];
            orderPrices[n] = prices[foundIndex];
            total += prices[foundIndex];
        }

        // ===== Daftar pesanan dan total =====
        System.out.println();
        System.out.println("========== ORDER LIST ==========");
        System.out.println(String.format("%-4s%-16s%s", "No", "Menu", "Price"));
        System.out.println("--------------------------------");
        for (int i = 0; i < orders.length; i++) {
            System.out.println(String.format("%-4d%-16s%s", (i + 1), orders[i], String.format(id, "Rp %,7d", orderPrices[i])));
        }
        System.out.println("--------------------------------");
        System.out.println(String.format("%-20s%s", "TOTAL", String.format(id, "Rp %,7d", total)));
        System.out.println("================================");
    }
}
```

**Output:**

![Output CampusCafe20](img/tugas2_output.png)
