package entity;

import core.DB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.Optional;

/** Access to the Derby "product_photo" table: photos uploaded in the admin, one JPEG per product. */
public class ProductPhotoDAO {

    /** An uploaded photo: JPEG bytes and when it was last saved (epoch millis). */
    public record Photo(byte[] jpeg, long updatedAt) {
    }

    public Optional<Photo> get(int productId) {
        String sql = "SELECT photo_data, updated_at FROM product_photo WHERE product_id = ?";
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setInt(1, productId);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next()
                        ? Optional.of(new Photo(rs.getBytes("photo_data"), rs.getTimestamp("updated_at").getTime()))
                        : Optional.empty();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database read failed", e);
        }
    }

    public boolean exists(int productId) {
        String sql = "SELECT 1 FROM product_photo WHERE product_id = ?";
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setInt(1, productId);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database read failed", e);
        }
    }

    /** Saves the photo for a product, replacing any earlier one. */
    public void save(int productId, byte[] jpeg) {
        Timestamp now = new Timestamp(System.currentTimeMillis());
        try (Connection c = DB.getInstance().connect()) {
            c.setAutoCommit(false);
            try (PreparedStatement update = c.prepareStatement(
                    "UPDATE product_photo SET photo_data = ?, updated_at = ? WHERE product_id = ?")) {
                update.setBytes(1, jpeg);
                update.setTimestamp(2, now);
                update.setInt(3, productId);
                if (update.executeUpdate() == 0) {
                    try (PreparedStatement insert = c.prepareStatement(
                            "INSERT INTO product_photo (product_id, photo_data, updated_at) VALUES (?, ?, ?)")) {
                        insert.setInt(1, productId);
                        insert.setBytes(2, jpeg);
                        insert.setTimestamp(3, now);
                        insert.executeUpdate();
                    }
                }
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Database write failed", e);
        }
    }

    public void delete(int productId) {
        String sql = "DELETE FROM product_photo WHERE product_id = ?";
        try (Connection c = DB.getInstance().connect(); PreparedStatement stmt = c.prepareStatement(sql)) {
            stmt.setInt(1, productId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Database write failed", e);
        }
    }
}
