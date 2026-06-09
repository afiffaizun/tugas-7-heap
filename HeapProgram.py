import csv

class HeapData:
    def __init__(self, id, nama):
        self.id = id
        self.nama = nama

    def __str__(self):
        return f"ID: {self.id} | Nama: {self.nama}"


class MinHeap:

    def __init__(self):
        self.heap = []

    def insert(self, data):
        self.heap.append(data)
        self.heapify_up(len(self.heap) - 1)

    def heapify_up(self, index):

        while index > 0:

            parent = (index - 1) // 2

            if self.heap[index].id < self.heap[parent].id:
                self.heap[index], self.heap[parent] = \
                    self.heap[parent], self.heap[index]
                index = parent
            else:
                break

    def heapify_down(self, index):

        size = len(self.heap)

        while True:

            left = 2 * index + 1
            right = 2 * index + 2
            smallest = index

            if left < size and \
               self.heap[left].id < self.heap[smallest].id:
                smallest = left

            if right < size and \
               self.heap[right].id < self.heap[smallest].id:
                smallest = right

            if smallest != index:
                self.heap[index], self.heap[smallest] = \
                    self.heap[smallest], self.heap[index]
                index = smallest
            else:
                break

    def delete_min(self):

        if not self.heap:
            return None

        root = self.heap[0]
        last = self.heap.pop()

        if self.heap:
            self.heap[0] = last
            self.heapify_down(0)

        return root

    def remove(self, target):

        for i, item in enumerate(self.heap):

            if item is target:

                last = self.heap.pop()

                if i < len(self.heap):
                    self.heap[i] = last
                    self.heapify_down(i)
                    self.heapify_up(i)

                return True

        return False

    def is_empty(self):
        return len(self.heap) == 0


class MaxHeap:

    def __init__(self):
        self.heap = []

    def insert(self, data):
        self.heap.append(data)
        self.heapify_up(len(self.heap) - 1)

    def heapify_up(self, index):

        while index > 0:

            parent = (index - 1) // 2

            if self.heap[index].id > self.heap[parent].id:
                self.heap[index], self.heap[parent] = \
                    self.heap[parent], self.heap[index]
                index = parent
            else:
                break

    def heapify_down(self, index):

        size = len(self.heap)

        while True:

            left = 2 * index + 1
            right = 2 * index + 2
            largest = index

            if left < size and \
               self.heap[left].id > self.heap[largest].id:
                largest = left

            if right < size and \
               self.heap[right].id > self.heap[largest].id:
                largest = right

            if largest != index:
                self.heap[index], self.heap[largest] = \
                    self.heap[largest], self.heap[index]
                index = largest
            else:
                break

    def delete_max(self):

        if not self.heap:
            return None

        root = self.heap[0]
        last = self.heap.pop()

        if self.heap:
            self.heap[0] = last
            self.heapify_down(0)

        return root

    def remove(self, target):

        for i, item in enumerate(self.heap):

            if item is target:

                last = self.heap.pop()

                if i < len(self.heap):
                    self.heap[i] = last
                    self.heapify_down(i)
                    self.heapify_up(i)

                return True

        return False

    def is_empty(self):
        return len(self.heap) == 0


# Objek Heap
min_heap = MinHeap()
max_heap = MaxHeap()


def tambah_data():

    id = int(input("Input ID   : "))
    nama = input("Input Nama : ")

    data = HeapData(id, nama)

    min_heap.insert(data)
    max_heap.insert(data)

    print("Data berhasil ditambahkan!")


def tampil_ascending():

    if min_heap.is_empty():
        print("Min Heap kosong!")
        return

    data = sorted(min_heap.heap, key=lambda x: x.id)

    print("\n=== DATA ASCENDING ===")

    for item in data:
        print(item)


def tampil_descending():

    if max_heap.is_empty():
        print("Max Heap kosong!")
        return

    data = sorted(max_heap.heap,
                  key=lambda x: x.id,
                  reverse=True)

    print("\n=== DATA DESCENDING ===")

    for item in data:
        print(item)


def hapus_min_heap():

    data = min_heap.delete_min()

    if data is None:
        print("Min Heap kosong!")
        return

    max_heap.remove(data)

    print("Data terhapus dari Min Heap:")
    print(data)


def hapus_max_heap():

    data = max_heap.delete_max()

    if data is None:
        print("Max Heap kosong!")
        return

    min_heap.remove(data)

    print("Data terhapus dari Max Heap:")
    print(data)


def import_csv():

    file_name = input("Masukkan nama file CSV: ")

    try:

        with open(file_name, newline='',
                  encoding='utf-8') as file:

            reader = csv.reader(file)

            next(reader)  # skip header

            for row in reader:

                id = int(row[0])
                nama = row[1]

                data = HeapData(id, nama)

                min_heap.insert(data)
                max_heap.insert(data)

        print("Import CSV berhasil!")

    except FileNotFoundError:
        print("File tidak ditemukan!")


# Main Program
while True:

    print("\n========================")
    print(" PROGRAM HEAPIFY PYTHON ")
    print("========================")
    print("1. Tambah Data")
    print("2. Tampilkan Ascending")
    print("3. Tampilkan Descending")
    print("4. Hapus Min Heap")
    print("5. Hapus Max Heap")
    print("6. Import CSV")
    print("0. Keluar")

    pilih = input("Pilih menu : ")

    if pilih == "1":
        tambah_data()

    elif pilih == "2":
        tampil_ascending()

    elif pilih == "3":
        tampil_descending()

    elif pilih == "4":
        hapus_min_heap()

    elif pilih == "5":
        hapus_max_heap()

    elif pilih == "6":
        import_csv()

    elif pilih == "0":
        print("Program selesai.")
        break

    else:
        print("Menu tidak tersedia!")