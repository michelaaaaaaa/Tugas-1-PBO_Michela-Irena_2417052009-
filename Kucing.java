public class Kucing {
    // Atribut (Properti)
    private String nama;
    private String ras;
    private int umur;

    // No-argument constructor
    // Disiapkan jika nanti ingin digunakan, tapi tidak dipanggil di main()
    public Kucing() {
        this.nama = "Belum diberi nama";
        this.ras = "Tidak diketahui";
        this.umur = 0;
    }

    // Parameterized constructor
    public Kucing(String nama, String ras, int umur) {
        this.nama = nama;
        this.ras = ras;
        this.umur = umur;
    }

    // Method untuk menampilkan informasi kucing
    public void tampilInfo() {
        System.out.println("Nama Kucing  : " + nama);
        System.out.println("Ras Kucing   : " + ras);
        System.out.println("Umur Kucing  : " + umur + " tahun");
    }

    // Method Overloading
    // Tanpa parameter
    public void bersuara() {
        System.out.println(nama + " mengeong: 'Meong!'");
    }

    // Dengan satu parameter
    public void bersuara(int jumlah) {
        for (int i = 1; i <= jumlah; i++) {
            System.out.println(nama + " mengeong ke-" + i + ": 'Meong!'");
        }
    }

    // Dengan dua parameter
    public void bersuara(String suara, int jumlah) {
        for (int i = 1; i <= jumlah; i++) {
            System.out.println(nama + " bersuara ke-" + i + ": '" + suara + "!'");
        }
    }

    // Main Method
    public static void main(String[] args) {
        // Hanya membuat objek dengan data lengkap (parameterized constructor)
        Kucing kucing2 = new Kucing("Milo", "Anggora", 2);
        kucing2.tampilInfo();
        kucing2.bersuara(3); // versi 1 parameter
        kucing2.bersuara("Rawrr", 2); // versi 2 parameter
    }
}
