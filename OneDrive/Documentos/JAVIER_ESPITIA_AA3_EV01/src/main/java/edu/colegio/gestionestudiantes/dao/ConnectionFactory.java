package edu.colegio.gestionestudiantes.dao;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;
import java.util.Objects;
import java.util.Properties;

/**
 * Fabrica un DataSource usando HikariCP leyendo propiedades desde application.properties.
 * Seguir el principio de única responsabilidad y separar la creación de conexiones.
 */
public class ConnectionFactory {

    private static HikariDataSource dataSource;

    /** Retorna un DataSource singleton. */
    public static synchronized DataSource getDataSource() {
        if (dataSource == null) {
            Properties p = new Properties();
            try {
                p.load(Objects.requireNonNull(ConnectionFactory.class.getClassLoader()
                    .getResourceAsStream("application.properties")));
            } catch (Exception e) {
                throw new RuntimeException("No se pudo cargar application.properties", e);
            }
            HikariConfig cfg = new HikariConfig();
            cfg.setJdbcUrl(p.getProperty("db.url"));
            cfg.setUsername(p.getProperty("db.user"));
            cfg.setPassword(p.getProperty("db.password"));
            cfg.setMaximumPoolSize(Integer.parseInt(p.getProperty("db.pool.max", "5")));
            cfg.setMinimumIdle(Integer.parseInt(p.getProperty("db.pool.min", "1")));
            cfg.setPoolName("ColegioPool");
            dataSource = new HikariDataSource(cfg);
        }
        return dataSource;
    }
}
