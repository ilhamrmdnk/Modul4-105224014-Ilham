public class MesinKopi {
    int kopi;
    int air;
    int susu;

//nomor 4
    public MesinKopi() {
        kopi = 0;
        air = 0;
        susu = 0;
    }

//nomor 2
    public void isiUlangBahan(int tambahKopi, int tambahAir, int tambahSusu) {
        kopi += tambahKopi;
        air += tambahAir;
        susu += tambahSusu;

        System.out.println("Bahan berhasil diisi ulang.");
    }

//nomor 3
    public boolean cekKetersediaanCappuccino() {
        return (kopi >= 15 && air >= 50 && susu >= 100);
    }
}