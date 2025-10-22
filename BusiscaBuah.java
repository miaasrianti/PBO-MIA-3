import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BusiscaBuah {
    public static void main(String[] args) throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("=== PROGRAM MENGHITUNG JUMLAH BUAH BU SISCA ===");

        // Input jumlah mangga
        System.out.print("Masukkan jumlah buah mangga: ");
        int mangga = Integer.parseInt(input.readLine());

        // Input jumlah jambu
        System.out.print("Masukkan jumlah buah jambu: ");
        int jambu = Integer.parseInt(input.readLine());

        // Hitung total buah
        int total = mangga + jambu;

        // Tampilkan hasil
        System.out.println("\n=== HASIL PEMBELIAN ===");
        System.out.println("Jumlah mangga : " + mangga);
        System.out.println("Jumlah jambu  : " + jambu);
        System.out.println("-----------------------------");
        System.out.println("Total buah    : " + total);
    }
}