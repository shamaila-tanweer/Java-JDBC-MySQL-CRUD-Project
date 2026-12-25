import java.sql.*;

public class ProductCRUD {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/product_db";
        String user = "root";
        String password = "YOUR_PASSWORD"; // change on your laptop only

        try (Connection con = DriverManager.getConnection(url, user, password)) {

            // CREATE
            String insert = "INSERT INTO products (id, name, price) VALUES (?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(insert)) {
                ps.setInt(1, 101);
                ps.setString(2, "T-Shirt");
                ps.setDouble(3, 999.0);
                ps.executeUpdate();
            }
            System.out.println("Product Added Successfully");

            // READ
            String select = "SELECT id, name, price FROM products WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(select)) {
                ps.setInt(1, 101);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        System.out.println("Product Details: " + rs.getInt("id") + ", "
                                + rs.getString("name") + ", " + rs.getDouble("price"));
                    }
                }
            }

            // UPDATE
            String update = "UPDATE products SET price = ? WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(update)) {
                ps.setDouble(1, 1299.0);
                ps.setInt(2, 101);
                ps.executeUpdate();
            }
            System.out.println("Price Updated Successfully");

            // DELETE
            String delete = "DELETE FROM products WHERE id = ?";
            try (PreparedStatement ps = con.prepareStatement(delete)) {
                ps.setInt(1, 101);
                ps.executeUpdate();
            }
            System.out.println("Product Deleted Successfully");

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }
}
