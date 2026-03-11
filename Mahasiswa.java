class Mahasiswa {
    // Modifier (private)
    private String nama;
    private int umur;

    // Constructor
    public Mahasiswa(String nama, int umur) {
        // this keyword
        this.nama = nama;
        this.umur = umur;
    }

    // Method dengan modifier public
    public void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }
}

 class Main {
    public static void main(String[] args) {
        // Membuat objek menggunakan constructor
        Mahasiswa mhs1 = new Mahasiswa("Suci", 20);

        // Memanggil method
        mhs1.tampilkanData();
    }
}