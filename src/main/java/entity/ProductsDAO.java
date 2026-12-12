package entity;

import core.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/** CRUD access to the Derby "product" table. */
public class ProductsDAO implements DAO<Products> {

    private static final String COLUMNS =
            "product_id, product_name, product_description, product_color, product_size, product_price";

    private Products read(ResultSet rs) throws SQLException {
        return new Products(
                rs.getInt("product_id"),
                rs.getString("product_name"),
                rs.getString("product_description"),
                rs.getString("product_color"),
                rs.getInt("product_size"),
                rs.getBigDecimal("product_price"));
    }

    /** Read one product by its product_id. */
    @Override
    public Optional<Products> get(int id) {
        String sql = "SELECT " + COLUMNS + " FROM product WHERE product_id = ?";
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? Optional.of(read(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database read failed", e);
        }
    }

    /** Read every product, ordered by product_id. */
    @Override
    public List<Products> getAll() {
        String sql = "SELECT " + COLUMNS + " FROM product ORDER BY product_id";
        List<Products> result = new ArrayList<>();
        try (Connection c = DB.getInstance().connect();
             PreparedStatement stmt = c.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                result.add(read(rs));
            }
            return result;
        } catch (SQLException e) {
            throw new IllegalStateException("Database read failed", e);
        }
    }

    /** Read products whose name, color or description contains the keyword (case-insensitive). */
    public List<Products> search(String keyword) {
        String like = "%" + keyword.toLowerCase(Locale.ROOT)
                .replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_") + "%";
        String sql = "SELECT " + COLUMNS + " FROM product"
                + " WHERE LOWER(product_name) LIKE ? ESCAPE '\\'"
                + " OR LOWER(product_color) LIKE ? ESCAPE '\\'"
                + " OR LOWER(product_description) LIKE ? ESCAPE '\\'"
                + " ORDER BY product_id";
        List<Products> result = new ArrayList<>();
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setString(1, like);
            stmt.setString(2, like);
            stmt.setString(3, like);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    result.add(read(rs));
                }
            }
            return result;
        } catch (SQLException e) {
            throw new IllegalStateException("Database search failed", e);
        }
    }

    /** Create a product. The generated product_id is written back into {@code value}. */
    @Override
    public void insert(Products value) {
        String sql = "INSERT INTO product (product_name, product_description, product_color, product_size, product_price)"
                + " VALUES (?, ?, ?, ?, ?)";
        try (Connection c = DB.getInstance().connect();
             PreparedStatement stmt = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            bindFields(stmt, value);
            stmt.executeUpdate();
            try (ResultSet keys = stmt.getGeneratedKeys()) {
                if (keys.next()) {
                    value.setId(keys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database insert failed", e);
        }
    }

    /** Update every column of the product with value.getId(). */
    @Override
    public void update(Products value) {
        String sql = "UPDATE product SET product_name = ?, product_description = ?, product_color = ?,"
                + " product_size = ?, product_price = ? WHERE product_id = ?";
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement(sql)) {
            bindFields(stmt, value);
            stmt.setInt(6, value.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Database update failed", e);
        }
    }

    /** Delete the product with value.getId(). */
    @Override
    public void delete(Products value) {
        try (Connection c = DB.getInstance().connect();
             PreparedStatement stmt = c.prepareStatement("DELETE FROM product WHERE product_id = ?")) {
            stmt.setInt(1, value.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Database delete failed", e);
        }
    }

    @Override
    public List<String> getColumnNames() {
        return Arrays.asList("product_id", "product_name", "product_description",
                "product_color", "product_size", "product_price");
    }

    private static void bindFields(PreparedStatement stmt, Products value) throws SQLException {
        stmt.setString(1, value.getName());
        stmt.setString(2, value.getDescription());
        stmt.setString(3, value.getColor());
        stmt.setInt(4, value.getSize());
        stmt.setBigDecimal(5, value.getPrice());
    }
}
