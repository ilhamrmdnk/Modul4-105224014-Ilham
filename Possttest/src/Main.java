import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan nomor HP: ");
        String noHp = input.nextLine();

        DompetDigital anton = new DompetDigital(nama, noHp);

        System.out.println("\n--- SIMULASI ---");

        anton.setor(50000);

        anton.bayar(60000);

        anton.setor(20000);

        anton.bayar(60000);

        anton.tampilSaldo();
    }
}