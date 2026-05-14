package soal2_polimorfisme;

public class BangunDatar {
    protected double panjang;
    protected double lebar;
    protected double tinggi;
    protected double sisi;
    protected double r;

    public double luas() {
        return panjang * lebar;
    }

    public double luas(double panjang, double tinggi) {
        return (panjang * tinggi) / 2;
    }

    public int luas(int sisi) {
        return sisi * sisi;
    }

    public void cetakLuas(String tipe, double luas) {
        System.out.println("Luas " + tipe + " adalah " + luas);
    }

    public void cetakLuas(String tipe, int luas) {
        System.out.println("Luas " + tipe + " adalah " + luas);
    }
}
