package app;

public class RentalPS5 extends RentalPS implements Bonus {
    boolean isMember;
    double totalBiaya;

    public RentalPS5(String namaPenyewa, int lamaSewa, double hargaPerJam, boolean isMember) {
        super(namaPenyewa, lamaSewa, hargaPerJam);
        this.isMember = isMember;
    }

    @Override
    public double hitungBiayaSewa() {
        totalBiaya = lamaSewa * hargaPerJam;
        if (isMember) {
            beriBonus(); // panggil bonus jika member
        }
        return totalBiaya;
    }

    @Override
    public void tampilkanInfo() {
        System.out.println("===== DATA PENYEWA PS5 =====");
        System.out.println("Nama Penyewa     : " + namaPenyewa);
        System.out.println("Lama Sewa        : " + lamaSewa + " jam");
        System.out.println("Harga per Jam    : Rp " + hargaPerJam);
        System.out.println("Status Member    : " + (isMember ? "Ya" : "Tidak"));
        System.out.println("Total Biaya Sewa : Rp " + hitungBiayaSewa());
        System.out.println("=============================");
    }

    @Override
    public void beriBonus() {
        // contoh: member dapat potongan 10%
        double potongan = totalBiaya * 0.10;
        totalBiaya -= potongan;
        System.out.println("Bonus member: Diskon 10% sebesar Rp " + potongan);
    }
}

