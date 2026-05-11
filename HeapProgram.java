import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.PriorityQueue;
import java.util.Scanner;

class HeapData {
    int id;
    String nama;

    public HeapData(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nama: " + nama;
    }
}

public class HeapProgram {

    // Min Heap (Ascending)
    static PriorityQueue<HeapData> minHeap = new PriorityQueue<>(
            (a, b) -> a.id - b.id
    );

    // Max Heap (Descending)
    static PriorityQueue<HeapData> maxHeap = new PriorityQueue<>(
            (a, b) -> b.id - a.id
    );

    static Scanner input = new Scanner(System.in);

    // Tambah data
    static void tambahData(int id, String nama) {

        HeapData data = new HeapData(id, nama);

        minHeap.add(data);
        maxHeap.add(data);

        System.out.println("Data berhasil ditambahkan!");
    }

    // Tampilkan ascending
    static void tampilAscending() {

        if (minHeap.isEmpty()) {
            System.out.println("Min Heap kosong!");
            return;
        }

        PriorityQueue<HeapData> temp = new PriorityQueue<>(minHeap);

        System.out.println("\n=== DATA ASCENDING (MIN HEAP) ===");

        while (!temp.isEmpty()) {
            System.out.println(temp.poll());
        }
    }

    // Tampilkan descending
    static void tampilDescending() {

        if (maxHeap.isEmpty()) {
            System.out.println("Max Heap kosong!");
            return;
        }

        PriorityQueue<HeapData> temp = new PriorityQueue<>(maxHeap);

        System.out.println("\n=== DATA DESCENDING (MAX HEAP) ===");

        while (!temp.isEmpty()) {
            System.out.println(temp.poll());
        }
    }

    // Hapus data dari min heap
    static void hapusMinHeap() {

        if (minHeap.isEmpty()) {
            System.out.println("Min Heap kosong!");
            return;
        }

        HeapData data = minHeap.poll();

        // Hapus juga dari max heap
        maxHeap.remove(data);

        System.out.println("Data terhapus dari Min Heap:");
        System.out.println(data);
    }

    // Hapus data dari max heap
    static void hapusMaxHeap() {

        if (maxHeap.isEmpty()) {
            System.out.println("Max Heap kosong!");
            return;
        }

        HeapData data = maxHeap.poll();

        // Hapus juga dari min heap
        minHeap.remove(data);

        System.out.println("Data terhapus dari Max Heap:");
        System.out.println(data);
    }

    // Import CSV
    static void importCSV(String fileName) {

        try {

            BufferedReader br = new BufferedReader(new FileReader(fileName));

            String line;

            // Skip header
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String nama = data[1];

                tambahData(id, nama);
            }

            br.close();

            System.out.println("\nData CSV berhasil diimport!");

        } catch (IOException e) {

            System.out.println("Gagal membaca file CSV!");
        }
    }

    // Main Program
    public static void main(String[] args) {

        int pilih;

        do {

            System.out.println("\n==========================");
            System.out.println("      PROGRAM HEAP");
            System.out.println("==========================");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Ascending");
            System.out.println("3. Tampilkan Descending");
            System.out.println("4. Hapus Data Min Heap");
            System.out.println("5. Hapus Data Max Heap");
            System.out.println("7. Import Data CSV");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:

                    System.out.print("Input ID   : ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Input Nama : ");
                    String nama = input.nextLine();

                    tambahData(id, nama);

                    break;

                case 2:

                    tampilAscending();

                    break;

                case 3:

                    tampilDescending();

                    break;

                case 4:

                    hapusMinHeap();

                    break;

                case 5:

                    hapusMaxHeap();

                    break;

                case 7:

                    System.out.print("Masukkan nama file CSV: ");
                    String fileCSV = input.nextLine();

                    importCSV(fileCSV);

                    break;

                case 0:

                    System.out.println("Program selesai.");

                    break;

                default:

                    System.out.println("Menu tidak tersedia!");
            }

        } while (pilih != 0);
    }
}