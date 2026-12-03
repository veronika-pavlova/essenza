package app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SaleRepository {

    private final Connection conn;

    public SaleRepository(Connect db) {
        this.conn = db.getConnection();
    }

    public List<Sale> loadAll() throws SQLException {

        List<Sale> list = new ArrayList<>();

        String sql = """
            SELECT id, perfumeId, perfumeName, brand,
                   quantity, unitPrice, totalPrice,
                   paymentMethod, saleDate
            FROM Sales
            ORDER BY id DESC
            """;

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                list.add(new Sale(
                    rs.getInt("id"),
                    rs.getInt("perfumeId"),
                    rs.getString("perfumeName"),
                    rs.getString("brand"),
                    rs.getInt("quantity"),
                    rs.getDouble("unitPrice"),
                    rs.getDouble("totalPrice"),
                    rs.getString("paymentMethod"),
                    rs.getString("saleDate")
                ));
            }
        }

        return list;
    }

    public void registerSale(int perfumeId, int quantity,
            String paymentMethod) throws SQLException {

        if (quantity <= 0) {
            throw new SQLException(
                "Количеството трябва да бъде положително!");
        }

        String updateSql = """
            UPDATE Perfumes
            SET quantity = quantity - ?
            WHERE id = ? AND quantity >= ?
            """;

        String insertSql = """
            INSERT INTO Sales
            (perfumeId, perfumeName, brand, quantity,
             unitPrice, totalPrice, paymentMethod)
            SELECT id, name, brand, ?, price,
                   ROUND(price * ?, 2), ?
            FROM Perfumes
            WHERE id = ?
            """;

        conn.setAutoCommit(false);

        try {

            try (PreparedStatement stmt =
                    conn.prepareStatement(updateSql)) {

                stmt.setInt(1, quantity);
                stmt.setInt(2, perfumeId);
                stmt.setInt(3, quantity);

                if (stmt.executeUpdate() == 0) {
                    throw new SQLException(
                        "Няма достатъчна наличност или парфюмът липсва!");
                }
            }

            try (PreparedStatement stmt =
                    conn.prepareStatement(insertSql)) {

                stmt.setInt(1, quantity);
                stmt.setInt(2, quantity);
                stmt.setString(3, paymentMethod);
                stmt.setInt(4, perfumeId);

                if (stmt.executeUpdate() != 1) {
                    throw new SQLException(
                        "Продажбата не може да бъде записана!");
                }
            }

            conn.commit();

        } catch (SQLException ex) {

            conn.rollback();
            throw ex;

        } finally {

            conn.setAutoCommit(true);
        }
    }
    public List<Object[]> loadBestSellers() throws SQLException {

    List<Object[]> list = new ArrayList<>();

    String sql = """
        SELECT perfumeName, brand,
               SUM(quantity) AS sold,
               SUM(totalPrice) AS total
        FROM Sales
        GROUP BY perfumeName, brand
        ORDER BY sold DESC
        """;

    try (PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            list.add(new Object[]{
                rs.getString("perfumeName"),
                rs.getString("brand"),
                rs.getInt("sold"),
                rs.getDouble("total")
            });
        }
    }

    return list;
}
}