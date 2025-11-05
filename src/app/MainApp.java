package app;

public class MainApp {
    public static void main(String[] args) {
        RentalPS5 penyewa1 = new RentalPS5("Tegar", 3, 10000, false);
        penyewa1.tampilkanInfo();

        System.out.println();

        RentalPS5 penyewa2 = new RentalPS5("Reza", 6, 10000, true);
        penyewa2.tampilkanInfo();

        System.out.println();

        RentalPS5 penyewa3 = new RentalPS5("Revan", 9, 10000, true);
        penyewa3.tampilkanInfo();
    }
}
