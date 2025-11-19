import java.util.Scanner;

public class Soal315 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // array 2D char kursi
        // inisialisasi kursi kosong (O)
        char[][] kursi = new char[5][6];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                kursi[i][j] = 'O';
            }
        }
        
        // variabel kontrol menu
        boolean running = true;
        
        // menu
        while (running) {
            System.out.println("\n=== SISTEM PEMESANAN KURSI BIOSKOP ===");
            System.out.println("1. Tampilkan denah kursi");
            System.out.println("2. Pesan kursi");
            System.out.println("3. Batalkan pemesanan kursi");
            System.out.println("4. Hitung jumlah kursi kosong dan terisi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");
            int pilihan = input.nextInt();
            
            // ketentuan setiap menu
            switch (pilihan) {
                case 1:
                    // menampilakn denah kursi
                    tampilkanDenah(kursi);
                    break;
                    
                case 2:
                    // booking kursi
                    pesanKursi(kursi, input);
                    break;
                    
                case 3:
                    // mebatalkan pemesanan
                    batalkanPemesanan(kursi, input);
                    break;
                    
                case 4:
                    // menghitung jumlah kursi kosong dan terisi
                    hitungKursi(kursi);
                    break;
                    
                case 5:
                    // keluar
                    System.out.println("Terima kasih telah menggunakan sistem pemesanan!");
                    running = false;
                    break;
                    
                default:
                    System.out.println("Pilihan tidak valid! Silakan pilih 1-5.");
            }
        }
        
        input.close();
    }
    
    // untuk menampilkan denah kursi
    static void tampilkanDenah(char[][] kursi) {
        System.out.println("\n=== DENAH KURSI BIOSKOP ===");
        System.out.println("   Kolom: 1 2 3 4 5 6");
        System.out.println("         -------------");
        for (int i = 0; i < 5; i++) {
            System.out.print("Baris " + (i + 1) + ": ");
            for (int j = 0; j < 6; j++) {
                System.out.print(kursi[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("\nKeterangan: O = Kosong, X = Terisi");
    }
    
    // untuk pesan kursi
    static void pesanKursi(char[][] kursi, Scanner input) {
        System.out.println("\n=== PESAN KURSI ===");
        System.out.print("Masukkan baris (1-5): ");
        int baris = input.nextInt();
        System.out.print("Masukkan kolom (1-6): ");
        int kolom = input.nextInt();
        
        // Validasi input
        if (baris < 1 || baris > 5 || kolom < 1 || kolom > 6) {
            System.out.println("Baris atau kolom tidak valid!");
            return;
        }
        
        // convert ke index array 
        int barisIndex = baris - 1;
        int kolomIndex = kolom - 1;
        
        // jika kursi masih 'O', ubah jadi 'X' (terpesan)
        if (kursi[barisIndex][kolomIndex] == 'O') {
            kursi[barisIndex][kolomIndex] = 'X';
            System.out.println("Kursi baris " + baris + " kolom " + kolom + 
                             " berhasil dipesan!");
        } 
        // jika kursi sudah 'X', tampilkan pesan bahwa kursi sudah terisi
        else {
            System.out.println("Maaf, kursi baris " + baris + " kolom " + kolom + 
                             " sudah terisi!");
        }
    }
    
    //untuk batalkan pemesanan
    static void batalkanPemesanan(char[][] kursi, Scanner input) {
        System.out.println("\n=== BATALKAN PEMESANAN ===");
        System.out.print("Masukkan baris (1-5): ");
        int baris = input.nextInt();
        System.out.print("Masukkan kolom (1-6): ");
        int kolom = input.nextInt();
        
        // Validasi input
        if (baris < 1 || baris > 5 || kolom < 1 || kolom > 6) {
            System.out.println("Baris atau kolom tidak valid!");
            return;
        }
        
        // Convert ke index array
        int barisIndex = baris - 1;
        int kolomIndex = kolom - 1;
        
        //jika kursi 'X', ubah jadi 'O'
        if (kursi[barisIndex][kolomIndex] == 'X') {
            kursi[barisIndex][kolomIndex] = 'O';
            System.out.println("Pemesanan kursi baris " + baris + " kolom " + kolom + 
                             " berhasil dibatalkan!");
        } 
        // jika kursi sudah 'O', tampilkan pesan kursi memang kosong
        else {
            System.out.println("Kursi baris " + baris + " kolom " + kolom + 
                             " memang kosong (tidak ada pemesanan)!");
        }
    }
    
    // untuk hitung jumlah kursi kosong dan terisi
    static void hitungKursi(char[][] kursi) {
        int kosong = 0;
        int terisi = 0;
        
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 6; j++) {
                if (kursi[i][j] == 'O') {
                    kosong++;
                } else if (kursi[i][j] == 'X') {
                    terisi++;
                }
            }
        }
        
        System.out.println("\n=== STATISTIK KURSI ===");
        System.out.println("Total kursi: 30");
        System.out.println("Kursi kosong: " + kosong);
        System.out.println("Kursi terisi: " + terisi);
        System.out.println("Persentase terisi: " + 
                         String.format("%.2f", (terisi * 100.0 / 30)) + "%");
    }
}


