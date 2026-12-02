package alumnos.excepciones;

import java.sql.SQLException;

public class DniRepetidoException extends AccesoDatosException {

    private static final long serialVersionUID = 1L;

    public DniRepetidoException(SQLException causa) {
        super(causa);
    }
}