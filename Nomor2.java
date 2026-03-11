
import java.util.Scanner;

public class Nomor2 {
    
    public static void hitungGanjilGenap(int awal, int akhir) {
        int ganjil = 0, genap = 0;
        
        System.out.print("Bilangan Ganjil: ");
        for (int i = awal; i <= akhir; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
                ganjil++;
            }
        }
        
        System.out.print("\nBilangan Genap: ");
        for (int i = awal; i <= akhir; i++) {
            if (i % 2 == 0) {
                System.out.print(i + " ");
                genap++;
            }
        }
        
        System.out.println("\nJumlah bilangan ganjil: " + ganjil);
        System.out.println("Jumlah bilangan genap: " + genap);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan batas awal: ");
        int awal = scanner.nextInt();
        
        System.out.print("Masukkan batas akhir: ");
        int akhir = scanner.nextInt();
        
        System.out.println();
        hitungGanjilGenap(awal, akhir);
        
        scanner.close();
    }
}
