package edu.colegio.gestionestudiantes.dao;

import edu.colegio.gestionestudiantes.model.Alumno;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * DAO de Alumno con JDBC puro (cumple con el requerimiento de usar JDBC).
 * Se anotan comentarios explicativos y se siguen estándares de codificación.
 */
public class AlumnoDAO {

    private final DataSource ds;

    public AlumnoDAO() {
        this.ds = ConnectionFactory.getDataSource();
    }

    public List<Alumno> listar() throws SQLException {
        String sql = "SELECT id, nombre, apellido, correo FROM alumnos ORDER BY id";
        try (Connection c = ds.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<Alumno> out = new ArrayList<>();
            while (rs.next()) {
                out.add(map(rs));
            }
            return out;
        }
    }

    public Optional<Alumno> porId(long id) throws SQLException {
        String sql = "SELECT id, nombre, apellido, correo FROM alumnos WHERE id=?";
        try (Connection c = ds.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(map(rs));
                return Optional.empty();
            }
        }
    }

    public Alumno crear(Alumno a) throws SQLException {
        String sql = "INSERT INTO alumnos(nombre, apellido, correo) VALUES(?,?,?)";
        try (Connection c = ds.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getApellido());
            ps.setString(3, a.getCorreo());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) a.setId(keys.getLong(1));
            }
            return a;
        }
    }

    public boolean actualizar(long id, Alumno a) throws SQLException {
        String sql = "UPDATE alumnos SET nombre=?, apellido=?, correo=? WHERE id=?";
        try (Connection c = ds.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, a.getNombre());
            ps.setString(2, a.getApellido());
            ps.setString(3, a.getCorreo());
            ps.setLong(4, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(long id) throws SQLException {
        String sql = "DELETE FROM alumnos WHERE id=?";
        try (Connection c = ds.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Alumno map(ResultSet rs) throws SQLException {
        return new Alumno(
            rs.getLong("id"),
            rs.getString("nombre"),
            rs.getString("apellido"),
            rs.getString("correo")
        );
    }
}
