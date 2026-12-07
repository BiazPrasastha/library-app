package library;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static final String APP_TITLE = "APLIKASI PERPUSTAKAAN";

    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrayList<Item> items = new ArrayList<Item>();

    public static void main(String[] args) {
        items.add(new Book("Dasar Pemrograman Java", 2022, "Penulis Contoh"));   
        items.add(new Item("Majalah Teknologi"));

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Pilih menu: ", 0, 8);

            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    showAll();
                    break;
                case 3:
                    Item found = findItem(readText("Kode (contoh LIB-001): "));
                    if (found == null) {
                        System.out.println("Data tidak ditemukan.");
                    } else {
                        found.showInfo();
                    }
                    break;
                case 4:
                    findItem(readInt("Tahun terbit minimal: ", 1900, 2100));
                    break;
                case 5:
                    borrowItem();
                    break;
                case 6:
                    returnItem();
                    break;
                case 7:
                    deleteItem();
                    break;
                case 8:
                    showPassingDemo();
                    break;
                default:
                    running = false;  
                    break;
            }
        }
        System.out.println("Terima kasih.");
    }

    private static void showMenu() {
        System.out.println("\n===== " + APP_TITLE + " =====");
        System.out.println("1. Tambah koleksi");
        System.out.println("2. Lihat semua koleksi");
        System.out.println("3. Cari berdasarkan kode");
        System.out.println("4. Cari berdasarkan tahun terbit");
        System.out.println("5. Pinjam");
        System.out.println("6. Kembalikan");
        System.out.println("7. Hapus koleksi");
        System.out.println("8. Demo passing parameter");
        System.out.println("0. Keluar");
        System.out.println("(Jumlah koleksi pernah dibuat: " + Item.getTotalCreated()
                + ", aktif: " + items.size() + ")");
    }

    private static void addItem() {
        System.out.println("Jenis: 1. Buku  2. Majalah/lainnya");
        int type = readInt("Pilih jenis: ", 1, 2);
        String title = readText("Judul: ");
        int year = readInt("Tahun terbit: ", 1900, 2100);

        Item item;
        if (type == 1) {
            item = new Book(title, year, readText("Penulis: "));
        } else {
            item = new Item(title, year);
        }
        items.add(item);
        System.out.println("Koleksi " + item.getId() + " berhasil ditambahkan.");
    }

    private static void showAll() {
        if (items.isEmpty()) {
            System.out.println("Belum ada koleksi.");
            return;
        }
        for (Item item : items) {
            System.out.println("------------------------------");
            item.showInfo();             
        }
    }

    private static Item findItem(String id) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId().equalsIgnoreCase(id)) {
                return items.get(i);
            }
        }
        return null;
    }

    private static Item findItem(int minYear) {
        int count = 0;
        for (Item item : items) {
            if (item.getYear() < minYear) {
                continue;                       
            }
            count++;
            System.out.println(item.getId() + " - " + item.getTitle() + " (" + item.getYear() + ")");
        }
        System.out.println("Ditemukan " + count + " koleksi.");
        return null;
    }

    private static void borrowItem() {
        Item item = findItem(readText("Kode (contoh LIB-001): "));
        if (item == null) {
            System.out.println("Data tidak ditemukan.");
        } else if (item.isBorrowed()) {
            System.out.println("Koleksi sedang dipinjam.");
        } else {
            String name = readText("Nama peminjam: ");
            item.borrow(name);
            System.out.println(name + " meminjam \"" + item.getTitle() + "\".");
        }
    }

    private static void returnItem() {
        Item item = findItem(readText("Kode (contoh LIB-001): "));
        if (item == null) {
            System.out.println("Data tidak ditemukan.");
        } else if (!item.isBorrowed()) {
            System.out.println("Koleksi ini tidak sedang dipinjam.");
        } else {
            int lateDays = readInt("Hari terlambat (0 jika tepat waktu): ", 0, 365);
            double fine = item.giveBack(lateDays);
            System.out.printf("Koleksi dikembalikan. Denda: Rp %,.0f%n", fine);
        }
    }

    private static void deleteItem() {
        Item item = findItem(readText("Kode yang dihapus: "));
        if (item == null) {
            System.out.println("Data tidak ditemukan.");
        } else if (item.isBorrowed()) {
            System.out.println("Gagal: koleksi sedang dipinjam.");
        } else {
            items.remove(item);
            System.out.println("Koleksi dihapus.");
        }
    }

    private static void showPassingDemo() {
        if (items.isEmpty()) {
            System.out.println("Belum ada koleksi.");
            return;
        }
        Item item = items.get(0);
        int loanDays = 7;

        System.out.println("Sebelum : loanDays = " + loanDays + ", judul = " + item.getTitle());
        changeNumber(loanDays); 
        changeTitle(item);      
        System.out.println("Sesudah : loanDays = " + loanDays + ", judul = " + item.getTitle());
        System.out.println("loanDays tetap 7 karena yang dikirim salinan nilainya.");
        System.out.println("Judul berubah karena salinan referensi menunjuk object yang sama.");
    }

    private static void changeNumber(int number) {
        number = number + 10;     
    }

    private static void changeTitle(Item item) {
        item.setTitle(item.getTitle() + " (revisi)"); 
    }

    private static String readText(String label) {
        while (true) {
            System.out.print(label);
            if (!scanner.hasNextLine()) {   
                System.out.println("\nInput ditutup, program selesai.");
                System.exit(0);
            }
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Tidak boleh kosong.");
        }
    }

    private static int readInt(String label, int min, int max) {
        while (true) {
            try {
                int number = Integer.parseInt(readText(label));
                if (number >= min && number <= max) {
                    return number;
                }
            } catch (NumberFormatException e) {
                
            }
            System.out.println("Masukkan bilangan bulat " + min + " - " + max + ".");
        }
    }
}
