public class Main {
    public static void main(String[] args) {

        // Nomor 1&5
        MesinKopi mesinLobby = new MesinKopi();

        mesinLobby.isiUlangBahan(20, 100, 150);

        if (mesinLobby.cekKetersediaanCappuccino()) {
            System.out.println("Bisa membuat Cappuccino");
        } else {
            System.out.println("Tidak cukup bahan");
        }
    }
}