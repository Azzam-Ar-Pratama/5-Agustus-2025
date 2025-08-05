import java.util.Scanner;

public class BelanjaBarang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan Nama Barang1: ");
        String namaBarang1 = input.nextLine();
        System.out.println("Masukkan harga Barang1: ");
        double hargaBarang1 = input.nextDouble();
        System.out.println("Masukan Nama Barang2: ");
        String namaBarang2 = input.next();
        System.out.println("Masukan harga Barang2: ");
        double hargaBarang2 = input.nextDouble();
        
        System.out.println("===========================");
        System.out.println("Nama Barang 1: " + namaBarang1);   
        System.out.println("Harga Barang 1: " + hargaBarang1);
        System.out.println("Nama Barang 2: " + namaBarang2);
        System.out.println("Harga Barang 2: " + hargaBarang2);
    }
}