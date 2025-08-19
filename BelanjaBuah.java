import java.util.Scanner;

public class BelanjaBuah {
    public static void main(String[] args) {
        // Deklarasi variabel
        int anggur = 12, kiwi = 15;
        double hargaAnggur = 14500, hargaKiwi = 10500;
        double total, bayar, kembalian;

        // Menghitung total belanja
        total = (anggur * hargaAnggur) + (kiwi * hargaKiwi);

        // Menampilkan detail belanja
        System.out.println("Jumlah Anggur yang dibeli: " + anggur + " dan Kiwi " + kiwi);
        System.out.println("Total pembayaran adalah: Rp " + total);

        // Meminta input pembayaran dari pengguna
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan Pembayaran: ");
        bayar = input.nextDouble();

        // Menghitung dan menampilkan kembalian
        kembalian = bayar - total;
        System.out.println("Kembalian Anda adalah: " + kembalian);

        // Menutup objek Scanner
        input.close();
    }
}
