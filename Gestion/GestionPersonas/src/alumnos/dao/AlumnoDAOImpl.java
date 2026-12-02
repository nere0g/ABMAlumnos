package alumnos.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import alumnos.excepciones.AccesoDatosException;
import alumnos.excepciones.DniRepetidoException;
import alumnos.modelo.Alumno;

public class AlumnoDAOImpl implements AlumnoDAO {

    private static final int ERROR_DNI_REPETIDO = 1062;

    @Override
    public List<Alumno> listar() throws AccesoDatosException {
        String sql = "{call sp_alumno_listar()}";
        List<Alumno> lista = new ArrayList<>();

        try (Connection con = Conexion.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {

            while (rs.next()) {
                lista.add(armarAlumno(rs));
            }

        } catch (SQLException ex) {
            throw traducir(ex);
        }
        return lista;
    }

    @Override
    public int insertar(Alumno a) throws AccesoDatosException {
        String sql = "{call sp_alumno_insertar(?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection con = Conexion.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setString(1, a.getDni());
            cs.setString(2, a.getNombre());
            cs.setString(3, a.getApellido());
            cs.setString(4, a.getCurso());
            cargarFecha(cs, 5, a.getFechaNacimiento());
            cargarTextoOpcional(cs, 6, a.getTelefono());
            cargarTextoOpcional(cs, 7, a.getEmail());

            cs.registerOutParameter(8, Types.INTEGER);
            cs.execute();

            return cs.getInt(8);

        } catch (SQLException ex) {
            throw traducir(ex);
        }
    }

    @Override
    public boolean modificar(Alumno a) throws AccesoDatosException {
        String sql = "{call sp_alumno_modificar(?, ?, ?, ?, ?, ?, ?, ?)}";

        try (Connection con = Conexion.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, a.getId());
            cs.setString(2, a.getDni());
            cs.setString(3, a.getNombre());
            cs.setString(4, a.getApellido());
            cs.setString(5, a.getCurso());
            cargarFecha(cs, 6, a.getFechaNacimiento());
            cargarTextoOpcional(cs, 7, a.getTelefono());
            cargarTextoOpcional(cs, 8, a.getEmail());

            return cs.executeUpdate() > 0;

        } catch (SQLException ex) {
            throw traducir(ex);
        }
    }

    @Override
    public void eliminar(int id) throws AccesoDatosException {
        String sql = "{call sp_alumno_eliminar(?)}";

        try (Connection con = Conexion.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, id);
            cs.executeUpdate();

        } catch (SQLException ex) {
            throw traducir(ex);
        }
    }

    @Override
    public Alumno buscarPorDni(String dni) throws AccesoDatosException {
        String sql = "{call sp_alumno_buscar_dni(?)}";

        try (Connection con = Conexion.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setString(1, dni);

            try (ResultSet rs = cs.executeQuery()) {
                return rs.next() ? armarAlumno(rs) : null;
            }

        } catch (SQLException ex) {
            throw traducir(ex);
        }
    }

    @Override
    public List<Alumno> filtrarPorCurso(String curso) throws AccesoDatosException {
        String sql = "{call sp_alumno_filtrar_curso(?)}";
        List<Alumno> lista = new ArrayList<>();

        try (Connection con = Conexion.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setString(1, curso);

            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    lista.add(armarAlumno(rs));
                }
            }

        } catch (SQLException ex) {
            throw traducir(ex);
        }
        return lista;
    }
    private Alumno armarAlumno(ResultSet rs) throws SQLException {
        Alumno a = new Alumno();
        a.setId(rs.getInt("id"));
        a.setDni(rs.getString("dni"));
        a.setNombre(rs.getString("nombre"));
        a.setApellido(rs.getString("apellido"));
        a.setCurso(rs.getString("curso"));

        java.sql.Date fecha = rs.getDate("fecha_nacimiento");
        a.setFechaNacimiento(fecha == null ? null : fecha.toLocalDate());

        a.setTelefono(rs.getString("telefono"));
        a.setEmail(rs.getString("email"));
        return a;
    }

    private void cargarFecha(CallableStatement cs, int posicion, LocalDate fecha)
            throws SQLException {
        if (fecha == null) {
            cs.setNull(posicion, Types.DATE);
        } else {
            cs.setDate(posicion, java.sql.Date.valueOf(fecha));
        }
    }

    private void cargarTextoOpcional(CallableStatement cs, int posicion, String texto)
            throws SQLException {
        if (texto == null || texto.isEmpty()) {
            cs.setNull(posicion, Types.VARCHAR);
        } else {
            cs.setString(posicion, texto);
        }
    }

    private AccesoDatosException traducir(SQLException ex) {
        if (ex.getErrorCode() == ERROR_DNI_REPETIDO) {
            return new DniRepetidoException(ex);
        }
        return new AccesoDatosException(ex);
    }
}