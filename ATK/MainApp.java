import java.sql.Connection;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Connection conn = DatabaseConnection.getConnection();
        ItemService itemService = new ItemService(conn);
        TransactionService transactionService = new TransactionService(conn);

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== MENU INVENTARIS & TRANSAKSI ===");
            System.out.println("1. Tambah Barang");
            System.out.println("2. Update Barang");
            System.out.println("3. Hapus Barang");
            System.out.println("4. Daftar Barang");
            System.out.println("5. Transaksi Penjualan");
            System.out.println("6. Riwayat Transaksi");
            System.out.println("7. Keluar");
            System.out.print("Pilih: ");

            choice = sc.nextInt();
            sc.nextLine(); // bersihkan buffer

            switch (choice) {
                case 1:
                    System.out.print("Nama barang: ");
                    String name = sc.nextLine();

                    System.out.print("Stok: ");
                    int stock = sc.nextInt();

                    System.out.print("Harga: ");
                    double price = sc.nextDouble();

                    Item item = new Item(0, name, stock, price);
                    itemService.create(item);
                    break;

                case 2:
                    System.out.print("ID barang: ");
                    int upId = sc.nextInt();

                    System.out.print("Stok baru: ");
                    int newStock = sc.nextInt();

                    System.out.print("Harga baru: ");
                    double newPrice = sc.nextDouble();

                    itemService.update(new Item(upId, "", newStock, newPrice));
                    break;

                case 3:
                    System.out.print("ID barang: ");
                    int delId = sc.nextInt();
                    itemService.delete(delId);
                    break;

                case 4:
                    itemService.read();
                    break;

                case 5:
                    System.out.print("ID barang: ");
                    int itemId = sc.nextInt();

                    System.out.print("Jumlah: ");
                    int qty = sc.nextInt();

                    transactionService.createTransaction(itemId, qty);
                    break;

                case 6:
                    transactionService.showTransactions();
                    break;

                case 7:
                    System.out.println("Program selesai");
                    break;

                default:
                    System.out.println("Menu tidak valid");
            }

        } while (choice != 7);
    }
}
