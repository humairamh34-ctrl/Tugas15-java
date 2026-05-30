import java.util.Random;
import java.util.Scanner;

public class Tugas15 {

    // Method untuk mengurutkan array (Ascending)
    public static void sortingAscending(int[] data) {
        for (int i = 0; i < data.length - 1; i++) {
            for (int j = 0; j < data.length - 1 - i; j++) {
                if (data[j] > data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }

    // Method untuk mencari data
    public static void cariData(int[] data, int key) {
        boolean ditemukan = false;

        for (int i = 0; i < data.length; i++) {
            if (data[i] == key) {
                System.out.println("Angka " + key +
                                   " ditemukan pada indeks ke-" + i);
                ditemukan = true;
            }
        }

        if (!ditemukan) {
            System.out.println("Angka yang dicari tidak ditemukan di dalam data array");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        // Jumlah data dapat diubah sesuai kebutuhan
        int jumlahData = 10;

        int[] data = new int[jumlahData];

        // Mengisi array dengan angka random 1-100
        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(100) + 1;
        }

        // Menampilkan data sebelum diurutkan
        System.out.print("Data Sebelum Diurutkan : ");
        for (int nilai : data) {
            System.out.print(nilai + " ");
        }

        // Sorting ascending (Tugas 5)
        sortingAscending(data);

        // Menampilkan data setelah diurutkan
        System.out.print("\nData Setelah Diurutkan : ");
        for (int nilai : data) {
            System.out.print(nilai + " ");
        }

        // Input key dari user
        System.out.print("\n\nMasukkan angka yang dicari : ");
        int key = input.nextInt();

        // Pencarian data (Tugas 10 & 15)
        cariData(data, key);

        input.close();
    }
}