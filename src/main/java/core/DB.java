package core;
import java.sql.*;
import org.flywaydb.core.Flyway;
public final class DB {
    // Override with -Dshoestore.db=jdbc:derby:<path>;create=true
    // Default: an embedded Derby DB in the current user's home folder (e.g. C:/Users/<you>/mugstoredb).
    // Flyway creates the tables from src/main/resources/db/migrations the first time the app connects.
    private static final String URL = System.getProperty(
            "shoestore.db",
            "jdbc:derby:" + System.getProperty("user.home").replace('\\', '/') + "/mugstoredb;create=true"
    );
    private DB() {
        Flyway flyway = new Flyway();
        flyway.setDataSource(URL, null, null);
        flyway.setLocations("db/migrations");
        flyway.migrate();
    }
    private static class Holder { static final DB INSTANCE = new DB(); }
    public static DB getInstance() { return Holder.INSTANCE; }
    public Connection connect() throws SQLException { return DriverManager.getConnection(URL); }
}
