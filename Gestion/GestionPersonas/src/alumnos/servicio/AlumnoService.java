package alumnos.servicio;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import alumnos.dao.AlumnoDAO;
import alumnos.dao.AlumnoDAOImpl;
import alumnos.excepciones.AccesoDatosException;
import alumnos.excepciones.DatosInvalidosException;
import alumnos.modelo.Alumno;

public class AlumnoService {

    private static final int EDAD_MINIMA = 12;
    private static final int EDAD_MAXIMA = 21;

    private static final Pattern FORMATO_NOMBRE =
            Pattern.compile("^\\p{L}+([ '\\-]\\p{L}+)*$");

    private static final String MENSAJE_NOMBRE_INVALIDO =
            "El nombre solo puede contener letras.";

    private static final String MENSAJE_APELLIDO_INVALIDO =
            "El apellido solo puede contener letras.";
    private static final Pattern FORMATO_CURSO =
            Pattern.compile("^(\\d+)\\s*[-\u00B0\u00BA/. ]\\s*(\\d+)$");

    private static final String MENSAJE_FORMATO_CURSO =
            "El curso tiene que escribirse así: año-división, por ejemplo 6-7.";

    private static final String MENSAJE_LARGO_DNI =
            "El Dni es Invalido";

    private static final String MENSAJE_FECHA_INVALIDA =
    		"La fecha no es valida";
    
    private static final String MENSAJE_EDAD_FUERA_DE_RANGO =
            "El alumno debe tener entre " + EDAD_MINIMA + " y " + EDAD_MAXIMA + " años.";
    private static final String MENSAJE_EMAIL_INVALIDO =
    		"Formato de email invalido";
    
    private static final String MENSAJE_DNI_NO_NUMERICO =
            "El DNI solo debe contener caracteres numéricos.";

    private static final String MENSAJE_DNI_8_DIGITOS =
            "El DNI debe tener solo 8 dígitos.";

    private final AlumnoDAO alumnoDAO = new AlumnoDAOImpl();

    public List<Alumno> listar() throws AccesoDatosException {
        return alumnoDAO.listar();
    }

    public int guardar(Alumno alumno) throws AccesoDatosException {
        validar(alumno);
        alumno.setCurso(normalizarCurso(alumno.getCurso()));
        return alumnoDAO.insertar(alumno);
    }

    public boolean modificar(Alumno alumno) throws AccesoDatosException {
        validar(alumno);
        alumno.setCurso(normalizarCurso(alumno.getCurso()));
        return alumnoDAO.modificar(alumno);
    }

    public void eliminar(int id) throws AccesoDatosException {
        alumnoDAO.eliminar(id);
    }

    public Alumno buscarPorDni(String dni) throws AccesoDatosException {
        String limpio = (dni == null) ? "" : dni.trim();
        validarFormatoDni(limpio);
        return alumnoDAO.buscarPorDni(limpio);
    }

    private void validarFormatoDni(String dni) {
        if (!dni.matches("\\d+")) {
            throw new DatosInvalidosException(MENSAJE_DNI_NO_NUMERICO);
        }
        if (dni.length() != 8) {
            throw new DatosInvalidosException(MENSAJE_DNI_8_DIGITOS);
        }
    }

    public List<Alumno> filtrarPorCurso(String curso) throws AccesoDatosException {
        String normalizado = normalizarCurso(curso);
        if (normalizado == null) {
            throw new DatosInvalidosException(MENSAJE_FORMATO_CURSO);
        }
        return alumnoDAO.filtrarPorCurso(normalizado);
    }

    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);
    
    public static boolean validarEmail(String email) 
    {
    	if (email == null || email.trim().isEmpty()) {
    		return false;
    	}
    	Matcher matcher = EMAIL_PATTERN.matcher(email);
    	return matcher.matches();
    }
    public void validar(Alumno alumno) {
        if (estaVacio(alumno.getDni())
                || estaVacio(alumno.getNombre())
                || estaVacio(alumno.getApellido())
                || estaVacio(alumno.getCurso())) {
            throw new DatosInvalidosException(
                    "DNI, nombre, apellido y curso son obligatorios.");
        }
        if (!FORMATO_NOMBRE.matcher(alumno.getNombre().trim()).matches()) {
            throw new DatosInvalidosException(MENSAJE_NOMBRE_INVALIDO);
        }
        if (!FORMATO_NOMBRE.matcher(alumno.getApellido().trim()).matches()) {
            throw new DatosInvalidosException(MENSAJE_APELLIDO_INVALIDO);
        }
        if (normalizarCurso(alumno.getCurso()) == null) {
            throw new DatosInvalidosException(MENSAJE_FORMATO_CURSO);
        }
        if (alumno.getDni().trim().length() != 8) {
        	throw new DatosInvalidosException(MENSAJE_LARGO_DNI);
        }
        
        

        LocalDate hoy = LocalDate.now();
        LocalDate nacimiento = alumno.getFechaNacimiento();
        if (nacimiento != null) {
            if (nacimiento.isAfter(hoy)) {
                throw new DatosInvalidosException(MENSAJE_FECHA_INVALIDA);
            }
            int edad = Period.between(nacimiento, hoy).getYears();
            if (edad < EDAD_MINIMA || edad > EDAD_MAXIMA) {
                throw new DatosInvalidosException(MENSAJE_EDAD_FUERA_DE_RANGO);
            }
        }
    	
    	String emailAlumno = alumno.getEmail();
    	if(validarEmail(emailAlumno) == false) {
        	throw new DatosInvalidosException(MENSAJE_EMAIL_INVALIDO);

    	}
    	
    }
    

    private String normalizarCurso(String texto) {
        if (texto == null) {
            return null;
        }
        Matcher m = FORMATO_CURSO.matcher(texto.trim());
        if (!m.matches()) {
            return null;
        }
        return m.group(1) + "\u00B0" + m.group(2);
    }

    private boolean estaVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}