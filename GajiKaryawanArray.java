import java.util.Scanner;
public class GajiKaryawanArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array gaji per golongan
        double[] gaji = {5000000, 6500000, 9500000};

        // Array persen lembur dalam bentuk desimal
        double[] lembur = {0.30, 0.32, 0.34, 0.36, 0.38};

        System.out.println("Masukan Golongan Karyawan (A/B/C): ");
        char golongan = input.next().toUpperCase().charAt(0);

        double gajiPokok = 0;
        boolean golonganValid = true;

        if (golongan == 'A') {
            gajiPokok = gaji[0];
        }else if (golongan == 'B') {
            gajiPokok = gaji[1];
        }else if (golongan == 'C') {
            gajiPokok = gaji[2];
        }else {
            golonganValid = false;
            System.out.println("Golongan Tidak Valid.");
        }

        int jamLembur = 0;
        double gajiLembur = 0;

        if (golonganValid) {
            System.out.println("Masukkan Jam Lembur: ");
            jamLembur = input.nextInt();

            if (jamLembur == 0) {
                gajiLembur = gajiPokok * 0; // tidak lembur
            }else if (jamLembur > 0 && jamLembur <= 5) {
                gajiLembur = gajiPokok * lembur[jamLembur -1];
            }else if (jamLembur > 5) {
                gajiLembur = gajiPokok * lembur[4]; // Lembur yang lebih dari 5 jam
            }else if (jamLembur < 0) {
                System.out.println("Jam Lembur Tidak Valid."); // Diluar jam lembur
            }
        }

        // Menghitung Total Gaji
        double totalGaji = gajiPokok + gajiLembur;

        // Hasil Output
        System.out.println("\n===== HASIL PERHITUNGAN GAJI =====");
        System.out.println("Golongan            : " + golongan);
        System.out.println("Gaji Pokok          : Rp " + gajiPokok);
        System.out.println("Jam Lembur          : " + jamLembur + " jam");
        System.out.println("Gaji Lembur         : Rp " + gajiLembur);
        System.out.println("Total Penghasilan   : Rp " + totalGaji);

        input.close();
    }
}
