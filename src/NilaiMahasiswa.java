import java.util.Scanner;

public class NilaiMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama mahasiswa: ");
        String nama = input.nextLine();

        System.out.print("Masukkan nilai tugas: ");
        double tugas = input.nextDouble();

        System.out.print("Masukkan nilai UTS: ");
        double uts = input.nextDouble();

        System.out.print("Masukkan nilai UAS: ");
        double uas = input.nextDouble();

        double rataRata = (tugas + uts + uas) / 3;
        String grade = "";

        if (rataRata >= 85) {
            grade = "A";
        } else if (rataRata >= 70) {
            grade = "B";
        } else if (rataRata >= 55) {
            grade = "C";
        } else if (rataRata >= 40) {
            grade = "D";
        } else {
            grade = "E";
        }

        System.out.println("===== HASIL NILAI MAHASISWA =====");
        System.out.println("Nama: " + nama);
        System.out.println("Nilai Rata-rata: " + rataRata);
        System.out.println("Grade: " + grade);
    }
}
