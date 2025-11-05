package app;

public abstract class RentalPS {
    String namaPenyewa;
    int lamaSewa;
    double hargaPerJam;

    public RentalPS(String namaPenyewa, int lamaSewa, double hargaPerJam) {
        this.namaPenyewa = namaPenyewa;
        this.lamaSewa = lamaSewa;
        this.hargaPerJam = hargaPerJam;
    }

    public abstract double hitungBiayaSewa();
    public abstract void tampilkanInfo();
}

