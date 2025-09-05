package edu.colegio.gestionestudiantes.service;

import edu.colegio.gestionestudiantes.dao.AlumnoDAO;
import edu.colegio.gestionestudiantes.model.Alumno;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Capa de servicio para aplicar reglas de negocio del dominio Alumno.
 */
public class AlumnoService {
    private final AlumnoDAO dao = new AlumnoDAO();

    public List<Alumno> listar() throws SQLException { return dao.listar(); }

    public Optional<Alumno> porId(long id) throws SQLException { return dao.porId(id); }

    public Alumno crear(Alumno a) throws SQLException { return dao.crear(a); }

    public boolean actualizar(long id, Alumno a) throws SQLException { return dao.actualizar(id, a); }

    public boolean eliminar(long id) throws SQLException { return dao.eliminar(id); }
}
