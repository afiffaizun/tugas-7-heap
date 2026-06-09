import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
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

class MinHeap {

    private ArrayList<HeapData> heap = new ArrayList<>();

    public void insert(HeapData data) {
        heap.add(data);
        heapifyUp(heap.size() - 1);
    }

    private void heapifyUp(int index) {

        while (index > 0) {

            int parent = (index - 1) / 2;

            if (heap.get(index).id < heap.get(parent).id) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void heapifyDown(int index) {

        int size = heap.size();

        while (true) {

            int left = (2 * index) + 1;
            int right = (2 * index) + 2;
            int smallest = index;

            if (left < size &&
                heap.get(left).id < heap.get(smallest).id) {
                smallest = left;
            }

            if (right < size &&
                heap.get(right).id < heap.get(smallest).id) {
                smallest = right;
            }

            if (smallest != index) {
                swap(index, smallest);
                index = smallest;
            } else {
                break;
            }
        }
    }

    public HeapData deleteMin() {

        if (heap.isEmpty()) {
            return null;
        }

        HeapData root = heap.get(0);
        HeapData last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }

        return root;
    }

    public void buildHeap() {

        for (int i = (heap.size() / 2) - 1; i >= 0; i--) {
            heapifyDown(i);
        }
    }

    private void swap(int a, int b) {

        HeapData temp = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, temp);
    }

    public boolean remove(HeapData target) {

        int index = heap.indexOf(target);

        if (index == -1)
            return false;

        HeapData last = heap.remove(heap.size() - 1);

        if (index < heap.size()) {
            heap.set(index, last);
            heapifyDown(index);
            heapifyUp(index);
        }

        return true;
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public ArrayList<HeapData> getData() {
        return new ArrayList<>(heap);
    }
}

class MaxHeap {

    private ArrayList<HeapData> heap = new ArrayList<>();

    public void insert(HeapData data) {

        heap.add(data);
        heapifyUp(heap.size() - 1);
    }

    private void heapifyUp(int index) {

        while (index > 0) {

            int parent = (index - 1) / 2;

            if (heap.get(index).id > heap.get(parent).id) {
                swap(index, parent);
                index = parent;
            } else {
                break;
            }
        }
    }

    private void heapifyDown(int index) {

        int size = heap.size();

        while (true) {

            int left = (2 * index) + 1;
            int right = (2 * index) + 2;
            int largest = index;

            if (left < size &&
                heap.get(left).id > heap.get(largest).id) {
                largest = left;
            }

            if (right < size &&
                heap.get(right).id > heap.get(largest).id) {
                largest = right;
            }

            if (largest != index) {
                swap(index, largest);
                index = largest;
            } else {
                break;
            }
        }
    }

    public HeapData deleteMax() {

        if (heap.isEmpty()) {
            return null;
        }

        HeapData root = heap.get(0);

        HeapData last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }

        return root;
    }

    public void buildHeap() {

        for (int i = (heap.size() / 2) - 1; i >= 0; i--) {
            heapifyDown(i);
        }
    }

    private void swap(int a, int b) {

        HeapData temp = heap.get(a);
        heap.set(a, heap.get(b));
        heap.set(b, temp);
    }

    public boolean remove(HeapData target) {

        int index = heap.indexOf(target);

        if (index == -1)
            return false;

        HeapData last = heap.remove(heap.size() - 1);

        if (index < heap.size()) {
            heap.set(index, last);
            heapifyDown(index);
            heapifyUp(index);
        }

        return true;
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public ArrayList<HeapData> getData() {
        return new ArrayList<>(heap);
    }
}

public class HeapProgram {

    static MinHeap minHeap = new MinHeap();
    static MaxHeap maxHeap = new MaxHeap();
    static Scanner input = new Scanner(System.in);

    static void tambahData(int id, String nama) {

        HeapData data = new HeapData(id, nama);

        minHeap.insert(data);
        maxHeap.insert(data);

        System.out.println("Data berhasil ditambahkan!");
    }

    static void tampilAscending() {

        if (minHeap.isEmpty()) {
            System.out.println("Min Heap kosong!");
            return;
        }

        ArrayList<HeapData> data = minHeap.getData();

        data.sort((a, b) -> Integer.compare(a.id, b.id));

        System.out.println("\n=== DATA ASCENDING ===");

        for (HeapData d : data) {
            System.out.println(d);
        }
    }

    static void tampilDescending() {

        if (maxHeap.isEmpty()) {
            System.out.println("Max Heap kosong!");
            return;
        }

        ArrayList<HeapData> data = maxHeap.getData();

        data.sort((a, b) -> Integer.compare(b.id, a.id));

        System.out.println("\n=== DATA DESCENDING ===");

        for (HeapData d : data) {
            System.out.println(d);
        }
    }

    static void hapusMinHeap() {

        HeapData data = minHeap.deleteMin();

        if (data == null) {
            System.out.println("Min Heap kosong!");
            return;
        }

        maxHeap.remove(data);

        System.out.println("Data terhapus dari Min Heap:");
        System.out.println(data);
    }

    static void hapusMaxHeap() {

        HeapData data = maxHeap.deleteMax();

        if (data == null) {
            System.out.println("Max Heap kosong!");
            return;
        }

        minHeap.remove(data);

        System.out.println("Data terhapus dari Max Heap:");
        System.out.println(data);
    }

    static void importCSV(String fileName) {

        try {

            BufferedReader br =
                new BufferedReader(new FileReader(fileName));

            String line;

            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0].trim());
                String nama = data[1].trim();

                tambahData(id, nama);
            }

            br.close();

            System.out.println("\nImport CSV berhasil!");

        } catch (IOException e) {

            System.out.println("Gagal membaca file CSV!");
        }
    }

    public static void main(String[] args) {

        int pilih;

        do {

            System.out.println("\n=======================");
            System.out.println("  PROGRAM HEAPIFY");
            System.out.println("======================");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampil Ascending");
            System.out.println("3. Tampil Descending");
            System.out.println("4. Hapus Min Heap");
            System.out.println("5. Hapus Max Heap");
            System.out.println("6. Import CSV");
            System.out.println("0. Keluar");
            System.out.print("Pilih Menu : ");

            pilih = input.nextInt();
            input.nextLine();

            switch (pilih) {

                case 1:

                    System.out.print("ID   : ");
                    int id = input.nextInt();
                    input.nextLine();

                    System.out.print("Nama : ");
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

                case 6:

                    System.out.print("Nama File CSV : ");
                    String file = input.nextLine();

                    importCSV(file);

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