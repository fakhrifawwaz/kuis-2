import java.util.Scanner;

public class Soal215 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //deklarasi
        double rataRata = 0;
        int i;
        String status = "lulus" ;

        double[][] nilai = new double[4][3];
        String[] namaSiswa = {"Siswa 1", "Siswa 2", "Siswa 3", "Siswa 4"};
        String[] namaMatkul = {"Matkul 1", "Matkul 2", "Matkul 3"};

        System.out.println("=== INPUT NILAI MAHASISWA ===");
        for (i = 0; i < 4; i++) {
            System.out.println("\n" + namaSiswa[i] + " : ");
            for (int j = 0 ; j < 3; j++ ){
                System.out.println("Masukkan nilai " + namaMatkul[j] + ": ");
                nilai[i][j] = sc.nextDouble();
            }
        }
        System.out.println("\n\n=== HASIL PENILAIAN ===");
        for (i = 0; i < 4; i++) {
            //mengitung rata-rata
            double totalNilai = 0;
            for (int j = 0; j < 3; j++) {
                totalNilai += nilai[i][j];
            }
            rataRata = totalNilai / 3;
            
            // lulus/tidak
            if (rataRata >= 60) {
                status = "Lulus";
            } else {
                status = "Tidak lulus";
            }
            
            System.out.println(namaSiswa[i] + ": rata-rata = " + 
                               String.format("%.2f", rataRata) + 
                               ", status = " + status);
            
            //detail nilai per matkul
            System.out.println("  Detail nilai:");
            for (int j = 0; j < 3; j++) {
                System.out.println("  - " + namaMatkul[j] + ": " + nilai[i][j]);
            }
            System.out.println();
        }

        sc.close();
    }
}
