
import java.util.Scanner;

public class Nomor3 {
    
    public static void hitungFaktorial(int n) {
        if (n < 0) {
            System.out.println("Nilai n harus >= 0");
            return;
        }
        
        if (n == 0 || n == 1) {
            System.out.println(n + "! = 1");
            return;
        }
        
        System.out.print(n + "! = ");
        long hasil = 1;
        
        for (int i = n; i >= 1; i--) {
            System.out.print(i);
            if (i > 1) System.out.print("*");
            hasil *= i;
        }
        
        System.out.println(" = " + hasil);
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan nilai n: ");
        int n = scanner.nextInt();
        
        System.out.println();
        hitungFaktorial(n);
        
        scanner.close();
    }
}
