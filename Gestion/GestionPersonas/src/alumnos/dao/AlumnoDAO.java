package alumnos.dao;

import java.util.List;

import alumnos.excepciones.AccesoDatosException;
import alumnos.modelo.Alumno;

public interface AlumnoDAO {

    List<Alumno> listar() throws AccesoDatosException;

    int insertar(Alumno alumno) throws AccesoDatosException;

    boolean modificar(Alumno alumno) throws AccesoDatosException;

    void eliminar(int id) throws AccesoDatosException;
    
    Alumno buscarPorDni(String dni) throws AccesoDatosException;

    List<Alumno> filtrarPorCurso(String curso) throws AccesoDatosException;
}