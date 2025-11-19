import java.util.Scanner;
import java.util.ArrayList;

public class Soal115 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        //memasukkan jumlah elemen
        System.out.println("Masukkan jumlah elemen array: ");
        int n = sc.nextInt();

        // membaca n bilangan bulat dan menyimpan ke array 1 dimensi 
        int [] bilangan = new int[n];
        System.out.println("Masukkan " + n + " bilangan bulat: ");
        for (int i = 0; i < n; i++) {
            System.out.print("Bilangan ke-" + (i + 1) + ": ");
            bilangan[i] = sc.nextInt();
        }

        // menghitung banyak bilangan genap dan ganjil
        // int genap = sc.nextInt();
        // int ganjil = sc.nextInt();
        ArrayList<Integer> genap = new ArrayList<>();
        ArrayList<Integer> ganjil = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (bilangan[i] % 2 == 0) {
                genap.add(bilangan[i]);
            } else {
                ganjil.add(bilangan[i]);
            }
        }

        //menampilkan hasil
        System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Jumlah bilangan genap: " + genap.size());
        System.out.println("Jumlah bilangan ganjil: " + ganjil.size());

        System.out.println("\nDaftar bilangan GENAP:");
        if (genap.isEmpty()) {
            System.out.println("Tidak ada bilangan genap");
        } else {
            for (int i = 0; i < genap.size(); i++) {
                System.out.println((i + 1) + ". " + genap.get(i));
            }
        }
        
        System.out.println("\nDaftar bilangan GANJIL:");
        if (ganjil.isEmpty()) {
            System.out.println("Tidak ada bilangan ganjil");
        } else {
            for (int i = 0; i < ganjil.size(); i++) {
                System.out.println((i + 1) + ". " + ganjil.get(i));
            }
        }

        sc.close();

    }
}