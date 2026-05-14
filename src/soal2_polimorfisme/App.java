package soal2_polimorfisme;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        BangunDatar bd;
        Scanner inputan = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("   MENGHITUNG LUAS PERSEGI PANJANG");
        System.out.println("=========================================");
        SegiEmpat persegiPanjang = new SegiEmpat();
        bd = persegiPanjang;
        System.out.print("Masukkan Panjang Persegi Panjang : ");
        bd.panjang = inputan.nextDouble();

        System.out.print("Masukkan Lebar Persegi Panjang   : ");
        bd.lebar = inputan.nextDouble();

        double luas = bd.luas();
        bd.cetakLuas("Persegi panjang", luas);
        System.out.println();

        System.out.println("=========================================");
        System.out.println("   MENGHITUNG LUAS SEGITIGA SIKU-SIKU");
        System.out.println("=========================================");
        Segitiga sikusiku = new Segitiga();
        bd = sikusiku;

        System.out.print("Masukkan Alas Segitiga           : ");
        bd.panjang = inputan.nextDouble();

        System.out.print("Masukkan Tinggi Segitiga         : ");
        bd.tinggi = inputan.nextDouble();

        double luas1 = bd.luas(bd.panjang, bd.tinggi);
        bd.cetakLuas("Segitiga siku-siku", luas1);
        System.out.println();

        System.out.println("=========================================");
        System.out.println("       MENGHITUNG LUAS PERSEGI");
        System.out.println("=========================================");
        SegiEmpat persegi = new SegiEmpat();

        System.out.print("Masukkan Sisi Persegi            : ");
        int sisi = inputan.nextInt();

        int luas2 = persegi.luas(sisi);
        persegi.cetakLuas("Persegi", luas2);
        System.out.println();

        System.out.println("=========================================");
        System.out.println("      MENGHITUNG LUAS LINGKARAN");
        System.out.println("=========================================");
        Lingkaran bulat = new Lingkaran();
        bd = bulat;

        System.out.print("Masukkan Jari-jari Lingkaran     : ");
        bd.r = inputan.nextDouble();

        double luas3 = bulat.luas(bd.r);
        bd.cetakLuas("Lingkaran", luas3);
        System.out.println("=========================================");

        inputan.close();
    }
}
