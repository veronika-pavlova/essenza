package app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PerfumeRepository {

    private final Connection conn;

    public PerfumeRepository(Connect db) {
        this.conn = db.getConnection();
    }

    public int count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM Perfumes";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }

    public List<Perfume> loadAll() throws SQLException {

        List<Perfume> list = new ArrayList<>();

        String sql = """
            SELECT id, name, brand, gender, concentration,
                   fragranceFamily, volume, price,
                   quantity, imagePath
            FROM Perfumes
            ORDER BY brand, name
            """;

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(new Perfume(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("brand"),
                        rs.getString("gender"),
                        rs.getString("concentration"),
                        rs.getString("fragranceFamily"),
                        rs.getInt("volume"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getString("imagePath")
                ));
            }
        }

        return list;
    }
    public List<String> loadBrands() throws SQLException {
    String sql = """
        SELECT DISTINCT brand
        FROM Perfumes
        ORDER BY brand
        """;

    List<String> list = new ArrayList<>();

    try (PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            list.add(rs.getString("brand"));
        }
    }

    return list;
}

public List<Perfume> search(String brand, String text)
        throws SQLException {

    String sql = """
        SELECT id, name, brand, gender, concentration,
               fragranceFamily, volume, price,
               quantity, imagePath
        FROM Perfumes
        WHERE (? IS NULL OR brand = ?)
        AND name LIKE ?
        ORDER BY brand, name
        """;

    List<Perfume> list = new ArrayList<>();

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, brand);
        stmt.setString(2, brand);
        stmt.setString(3, "%" + text + "%");

        try (ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(new Perfume(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("brand"),
                        rs.getString("gender"),
                        rs.getString("concentration"),
                        rs.getString("fragranceFamily"),
                        rs.getInt("volume"),
                        rs.getDouble("price"),
                        rs.getInt("quantity"),
                        rs.getString("imagePath")
                ));
            }
        }
    }

    return list;
}
public int insert(Perfume p) throws SQLException {

    String sql = """
        INSERT INTO Perfumes
        (name, brand, gender, concentration,
         fragranceFamily, volume, price, quantity, imagePath)
        VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, p.getName());
        stmt.setString(2, p.getBrand());
        stmt.setString(3, p.getGender());
        stmt.setString(4, p.getConcentration());
        stmt.setString(5, p.getFragranceFamily());
        stmt.setInt(6, p.getVolume());
        stmt.setDouble(7, p.getPrice());
        stmt.setInt(8, p.getQuantity());
        stmt.setString(9, p.getImagePath());

        return stmt.executeUpdate();
    }
}
public int delete(int id) throws SQLException {

    String sql = "DELETE FROM Perfumes WHERE id = ?";

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, id);

        return stmt.executeUpdate();
    }
}
public int update(Perfume p) throws SQLException {

    String sql = """
        UPDATE Perfumes
        SET name = ?, brand = ?, gender = ?,
            concentration = ?, fragranceFamily = ?,
            volume = ?, price = ?, quantity = ?,
            imagePath = ?
        WHERE id = ?
        """;

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, p.getName());
        stmt.setString(2, p.getBrand());
        stmt.setString(3, p.getGender());
        stmt.setString(4, p.getConcentration());
        stmt.setString(5, p.getFragranceFamily());
        stmt.setInt(6, p.getVolume());
        stmt.setDouble(7, p.getPrice());
        stmt.setInt(8, p.getQuantity());
        stmt.setString(9, p.getImagePath());
        stmt.setInt(10, p.getId());

        return stmt.executeUpdate();
    }
}
public int updateQuantity(int id, int quantity) throws SQLException {
    String sql = "UPDATE Perfumes SET quantity = ? WHERE id = ?";

    try (PreparedStatement stmt = conn.prepareStatement(sql)) {
        stmt.setInt(1, quantity);
        stmt.setInt(2, id);

        return stmt.executeUpdate();
    }
}
public List<Perfume> loadAvailable() throws SQLException {

    List<Perfume> list = new ArrayList<>();

    String sql = """
        SELECT id, name, brand, gender, concentration,
               fragranceFamily, volume, price,
               quantity, imagePath
        FROM Perfumes
        WHERE quantity > 0
        ORDER BY brand, name
        """;

    try (PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            list.add(new Perfume(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("brand"),
                rs.getString("gender"),
                rs.getString("concentration"),
                rs.getString("fragranceFamily"),
                rs.getInt("volume"),
                rs.getDouble("price"),
                rs.getInt("quantity"),
                rs.getString("imagePath")
            ));
        }
    }

    return list;
}
}