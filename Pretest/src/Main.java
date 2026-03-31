public class Main {
    public static void main(String[] args) {
        Mahasiswa mhsBaru = Mahasiswa("Moh Ilham Ramadhan Kurniawan", 20, "Ilmu Komputer");

        System.out.println("Nama: " + mhsBaru.nama);
        System.out.println("Umur: " + mhsBaru.umur);
        System.out.println("Jurusan: " + mhsBaru.jurusan);
    }
}