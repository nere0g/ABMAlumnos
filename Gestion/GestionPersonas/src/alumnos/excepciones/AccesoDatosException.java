package alumnos.excepciones;

import java.sql.SQLException;

public class AccesoDatosException extends Exception {

    private static final long serialVersionUID = 1L;

    private final int codigoError;

    public AccesoDatosException(SQLException causa) {
        super(causa.getMessage(), causa);
        this.codigoError = causa.getErrorCode();
    }

    public int getCodigoError() {
        return codigoError;
    }
}