import java.sql.*;
import java.util.Date;
import java.text.DecimalFormat;

public class TransactionService {

    private Connection conn;

    public TransactionService(Connection conn) {
        this.conn = conn;
    }

    public void createTransaction(int itemId, int qty) {
        try {
            conn.setAutoCommit(false);

            ResultSet rs = conn.createStatement()
                    .executeQuery("SELECT * FROM items WHERE id=" + itemId);

            if (!rs.next()) {
                throw new Exception("Barang tidak ditemukan");
            }

            int stock = rs.getInt("stock");
            double price = rs.getDouble("price");

            if (stock < qty) {
                throw new Exception("Stok tidak mencukupi");
            }

            double total = qty * price;

            PreparedStatement insert = conn.prepareStatement(
                "INSERT INTO transactions VALUES (NULL, ?, ?, ?, NOW())"
            );
            insert.setInt(1, itemId);
            insert.setInt(2, qty);
            insert.setDouble(3, total);
            insert.executeUpdate();

            PreparedStatement updateStock = conn.prepareStatement(
                "UPDATE items SET stock=? WHERE id=?"
            );
            updateStock.setInt(1, stock - qty);
            updateStock.setInt(2, itemId);
            updateStock.executeUpdate();

            conn.commit();
            DecimalFormat df = new DecimalFormat("#,###.00");
            System.out.println("Transaksi berhasil | Total: Rp " + df.format(total));

        } catch (Exception e) {
            try { conn.rollback(); } catch (SQLException ex) {}
            System.out.println(e.getMessage());
        }
    }

    public void showTransactions() {
    try {
        DecimalFormat df = new DecimalFormat("#,###");

        ResultSet rs = conn.createStatement()
                .executeQuery("SELECT * FROM transactions");

        while (rs.next()) {
            double total = rs.getDouble("total_price");

            System.out.println(
                rs.getInt("id") +
                " | Item ID: " + rs.getInt("item_id") +
                " | Qty: " + rs.getInt("quantity") +
                " | Total: Rp " + df.format(total)
            );
        }
    } catch (SQLException e) {
        System.out.println(e.getMessage());
    }
    }
}
