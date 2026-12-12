package core;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Enumeration;

/**
 * Shuts down the embedded Derby engine when the web app stops or is redeployed.
 * Without this, a redeployed copy of the app cannot open the database because the
 * old copy still holds Derby's lock on it until Tomcat restarts.
 */
@WebListener
public class DerbyShutdownListener implements ServletContextListener {

    @Override
    public void contextDestroyed(ServletContextEvent sce) {
        try {
            DriverManager.getConnection("jdbc:derby:;shutdown=true");
        } catch (SQLException e) {
            // XJ015 means Derby shut down cleanly; anything else is worth a log line but not fatal.
            if (!"XJ015".equals(e.getSQLState())) {
                sce.getServletContext().log("Derby shutdown: " + e.getMessage());
            }
        }
        ClassLoader appLoader = Thread.currentThread().getContextClassLoader();
        Enumeration<Driver> drivers = DriverManager.getDrivers();
        while (drivers.hasMoreElements()) {
            Driver driver = drivers.nextElement();
            if (driver.getClass().getClassLoader() == appLoader) {
                try {
                    DriverManager.deregisterDriver(driver);
                } catch (SQLException ignored) {
                    // nothing else to clean up
                }
            }
        }
    }
}
