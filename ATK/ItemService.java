import java.sql.*;

public class ItemService implements CrudService<Item> {

    private Connection conn;

    public ItemService(Connection conn) {
        this.conn = conn;
    }

    public void create(Item item) {
        try {
            String sql = "INSERT INTO items VALUES (NULL, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, item.name);
            ps.setInt(2, item.stock);
            ps.setDouble(3, item.price);
            ps.executeUpdate();
            System.out.println("Barang berhasil ditambahkan");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void read() {
        try {
            ResultSet rs = conn.createStatement()
                    .executeQuery("SELECT * FROM items");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getInt("stock") + " | " +
                    rs.getDouble("price")
                );
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void update(Item item) {
        try {
            String sql = "UPDATE items SET stock=?, price=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, item.stock);
            ps.setDouble(2, item.price);
            ps.setInt(3, item.id);
            ps.executeUpdate();
            System.out.println("Barang berhasil diupdate");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void delete(int id) {
        try {
            String sql = "DELETE FROM items WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Barang berhasil dihapus");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
