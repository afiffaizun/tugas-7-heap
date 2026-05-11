import heapq
import csv

# Min Heap dan Max Heap
min_heap = []
max_heap = []


# Tambah data
def tambah_data(id, nama):

    # Min Heap
    heapq.heappush(min_heap, (id, nama))

    # Max Heap
    heapq.heappush(max_heap, (-id, nama))

    print("Data berhasil ditambahkan!")


# Tampilkan ascending
def tampil_ascending():

    if len(min_heap) == 0:
        print("Min Heap kosong!")
        return

    temp = min_heap.copy()

    print("\n=== DATA ASCENDING (MIN HEAP) ===")

    while temp:
        data = heapq.heappop(temp)
        print(f"ID: {data[0]} | Nama: {data[1]}")


# Tampilkan descending
def tampil_descending():

    if len(max_heap) == 0:
        print("Max Heap kosong!")
        return

    temp = max_heap.copy()

    print("\n=== DATA DESCENDING (MAX HEAP) ===")

    while temp:
        data = heapq.heappop(temp)
        print(f"ID: {-data[0]} | Nama: {data[1]}")


# Hapus data min heap
def hapus_min_heap():

    if len(min_heap) == 0:
        print("Min Heap kosong!")
        return

    data = heapq.heappop(min_heap)

    # Hapus juga dari max heap
    max_heap.remove((-data[0], data[1]))
    heapq.heapify(max_heap)

    print("Data terhapus dari Min Heap:")
    print(f"ID: {data[0]} | Nama: {data[1]}")


# Hapus data max heap
def hapus_max_heap():

    if len(max_heap) == 0:
        print("Max Heap kosong!")
        return

    data = heapq.heappop(max_heap)

    # Hapus juga dari min heap
    min_heap.remove((-data[0], data[1]))
    heapq.heapify(min_heap)

    print("Data terhapus dari Max Heap:")
    print(f"ID: {-data[0]} | Nama: {data[1]}")


# Import CSV
def import_csv(file_name):

    try:

        with open(file_name, mode='r') as file:

            csv_reader = csv.DictReader(file)

            for row in csv_reader:

                id = int(row['id'])
                nama = row['nama']

                tambah_data(id, nama)

        print("\nData CSV berhasil diimport!")

    except FileNotFoundError:

        print("File CSV tidak ditemukan!")

    except Exception as e:

        print("Terjadi kesalahan:", e)


# Main Program
def main():

    while True:

        print("\n==========================")
        print("      PROGRAM HEAP")
        print("==========================")
        print("1. Tambah Data")
        print("2. Tampilkan Ascending")
        print("3. Tampilkan Descending")
        print("4. Hapus Data Min Heap")
        print("5. Hapus Data Max Heap")
        print("7. Import Data CSV")
        print("0. Keluar")

        pilih = input("Pilih menu: ")

        # Tambah data
        if pilih == '1':

            id = int(input("Input ID   : "))
            nama = input("Input Nama : ")

            tambah_data(id, nama)

        # Ascending
        elif pilih == '2':

            tampil_ascending()

        # Descending
        elif pilih == '3':

            tampil_descending()

        # Hapus min heap
        elif pilih == '4':

            hapus_min_heap()

        # Hapus max heap
        elif pilih == '5':

            hapus_max_heap()

        # Import CSV
        elif pilih == '7':

            file_csv = input("Masukkan nama file CSV: ")

            import_csv(file_csv)

        # Keluar
        elif pilih == '0':

            print("Program selesai.")
            break

        else:

            print("Menu tidak tersedia!")


# Jalankan program
if __name__ == "__main__":
    main()