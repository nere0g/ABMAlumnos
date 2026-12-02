package alumnos.vista;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.beans.Beans;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

import alumnos.excepciones.AccesoDatosException;
import alumnos.excepciones.DatosInvalidosException;
import alumnos.excepciones.DniRepetidoException;
import alumnos.modelo.Alumno;
import alumnos.servicio.AlumnoService;

import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;

public class FrmAlumnos extends JFrame {

	private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/uuuu")
			.withResolverStyle(ResolverStyle.STRICT);

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtId;
	private JTextField txtDni;
	private JTextField txtNombre;
	private JTextField txtApellido;
	private JTextField txtTelefono;
	private JTextField txtCurso;
	private JTextField txtEmail;
	private JTextField txtFechaNac;
	private JTable tabla;
	private final AlumnoService alumnoService = new AlumnoService();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmAlumnos frame = new FrmAlumnos();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FrmAlumnos() {
		setResizable(false);
		setTitle("Gestión de Alumnos");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 780, 560);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitulo = new JLabel("Gestión de Alumnos");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblTitulo.setBounds(20, 10, 300, 30);
		contentPane.add(lblTitulo);

		JLabel lblId = new JLabel("ID:");
		lblId.setBounds(20, 55, 90, 25);
		contentPane.add(lblId);

		txtId = new JTextField();
		txtId.setEditable(false);
		txtId.setBounds(120, 55, 230, 25);
		contentPane.add(txtId);
		txtId.setColumns(10);

		JLabel lblDni = new JLabel("DNI:");
		lblDni.setBounds(20, 90, 90, 25);
		contentPane.add(lblDni);

		txtDni = new JTextField();
		txtDni.setBounds(120, 90, 230, 25);
		contentPane.add(txtDni);
		txtDni.setColumns(10);

		JLabel lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(20, 125, 90, 25);
		contentPane.add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setBounds(120, 125, 230, 25);
		contentPane.add(txtNombre);
		txtNombre.setColumns(10);

		JLabel lblApellido = new JLabel("Apellido:");
		lblApellido.setBounds(20, 160, 90, 25);
		contentPane.add(lblApellido);

		txtApellido = new JTextField();
		txtApellido.setBounds(120, 160, 230, 25);
		contentPane.add(txtApellido);
		txtApellido.setColumns(10);

		JLabel lblTelefono = new JLabel("Telefono:");
		lblTelefono.setBounds(380, 55, 90, 25);
		contentPane.add(lblTelefono);

		txtTelefono = new JTextField();
		txtTelefono.setBounds(480, 55, 230, 25);
		contentPane.add(txtTelefono);
		txtTelefono.setColumns(10);

		JLabel lblEmail = new JLabel("Email:");
		lblEmail.setBounds(380, 90, 90, 25);
		contentPane.add(lblEmail);

		txtEmail = new JTextField();
		txtEmail.setBounds(480, 90, 230, 25);
		contentPane.add(txtEmail);
		txtEmail.setColumns(10);

		JLabel lblFechaNac = new JLabel("Fecha nac.:");
		lblFechaNac.setBounds(380, 125, 90, 25);
		contentPane.add(lblFechaNac);

		txtFechaNac = new JTextField();
		txtFechaNac.setBounds(480, 125, 230, 25);
		contentPane.add(txtFechaNac);
		txtFechaNac.setColumns(10);

		JLabel lblAyudaFecha = new JLabel("(dd/mm/aaaa)");
		lblAyudaFecha.setBounds(379, 142, 120, 20);
		contentPane.add(lblAyudaFecha);

		txtCurso = new JTextField();
		txtCurso.setBounds(480, 162, 230, 25);
		contentPane.add(txtCurso);
		txtCurso.setColumns(10);

		JLabel lblCurso = new JLabel("Curso:");
		lblCurso.setBounds(380, 160, 90, 25);
		contentPane.add(lblCurso);
		JLabel lblAyudaCurso = new JLabel("(ej: 6-7)");
		lblAyudaCurso.setBounds(380, 173, 120, 18);
		contentPane.add(lblAyudaCurso);

		JButton btnGuardar = new JButton("Guardar");
		btnGuardar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnGuardarClick();
			}
		});
		btnGuardar.setBounds(20, 200, 110, 30);
		contentPane.add(btnGuardar);

		JButton btnModificar = new JButton("Modificar");
		btnModificar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnModificarClick();
			}
		});
		btnModificar.setBounds(142, 200, 110, 30);
		contentPane.add(btnModificar);

		JButton btnEliminar = new JButton("Eliminar");
		btnEliminar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnEliminarClick();
			}
		});
		btnEliminar.setBounds(264, 200, 110, 30);
		contentPane.add(btnEliminar);

		JButton btnBuscar = new JButton("Buscar x DNI");
		btnBuscar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				btnBuscarClick();
			}
		});
		btnBuscar.setBounds(386, 200, 110, 30);
		contentPane.add(btnBuscar);

		JButton btnLimpiar = new JButton("Limpiar");
		btnLimpiar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        limpiarCampos();
		        cargarTabla();
		    }
		});
	
		btnLimpiar.setBounds(630, 200, 110, 30);
		contentPane.add(btnLimpiar);

		JButton btnCurso = new JButton("Filtrar curso");
		btnCurso.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				filtrarCurso();
			}
		});
		btnCurso.setBounds(508, 200, 110, 30);
		contentPane.add(btnCurso);

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(20, 250, 730, 250);
		contentPane.add(scrollPane);

		tabla = new JTable();
		tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabla.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "ID", "DNI", "Apellido", "Nombre", "Curso", "Fecha nac.", "Tel\u00E9fono", "Email" }) {
			boolean[] columnEditables = new boolean[] { false, false, false, false, false, false, false, false };

			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		tabla.getSelectionModel().addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				if (!e.getValueIsAdjusting()) {
					tablaFilaSeleccionada();
				}
			}
		});
		scrollPane.setViewportView(tabla);

		if (!Beans.isDesignTime()) {
			cargarTabla();
		}

	}

	private DefaultTableModel modelo() {
		return (DefaultTableModel) tabla.getModel();
	}

	private void cargarTabla() {
	    modelo().setRowCount(0);
	    try {
	        mostrarEnTabla(alumnoService.listar());
	    } catch (AccesoDatosException ex) {
	        mostrarError("No se pudo cargar el listado de alumnos.", ex);
	    }
	}

	private void mostrarEnTabla(List<Alumno> alumnos) {
	    DefaultTableModel modelo = modelo();
	    modelo.setRowCount(0);
	    for (Alumno a : alumnos) {
	        Object[] fila = {
	            a.getId(),
	            a.getDni(),
	            a.getApellido(),
	            a.getNombre(),
	            a.getCurso(),
	            fechaATexto(a.getFechaNacimiento()),
	            a.getTelefono(),
	            a.getEmail()
	        };
	        modelo.addRow(fila);
	    }
	}

	private void btnGuardarClick() {
		Alumno alumno = leerFormulario();
		if (alumno == null) {
			return;
		}
		try {
			int idNuevo = alumnoService.guardar(alumno);

			JOptionPane.showMessageDialog(this, "Alumno guardada con el número " + idNuevo + ".");
			limpiarCampos();
			cargarTabla();

		} catch (DniRepetidoException ex) {
			JOptionPane.showMessageDialog(this, "Ya existe un alumno con ese DNI.", "DNI repetido",
					JOptionPane.WARNING_MESSAGE);
		} catch (AccesoDatosException ex) {
			mostrarError("No se pudo guardar al alumno.", ex);
		} catch (DatosInvalidosException ex) {
		    JOptionPane.showMessageDialog(this, ex.getMessage(), "Fecha inválida",
		            JOptionPane.WARNING_MESSAGE);
		}
	}

	private void btnModificarClick() {
		if (txtId.getText().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Primero seleccioná un alumno de la lista o buscala por DNI.");
			return;
		}
		Alumno alumno = leerFormulario();
		if (alumno == null) {
			return;
		}
		try {
			alumno.setId(Integer.parseInt(txtId.getText()));

			if (alumnoService.modificar(alumno)) {
				JOptionPane.showMessageDialog(this, "Datos modificados.");
			} else {
				JOptionPane.showMessageDialog(this, "No se modificó nada. Puede que ese alumno ya no exista.");
			}
			limpiarCampos();
			cargarTabla();

		} catch (DniRepetidoException ex) {
			JOptionPane.showMessageDialog(this, "Ese DNI ya pertenece a otro alumno.", "DNI repetido",
					JOptionPane.WARNING_MESSAGE);
		} catch (AccesoDatosException ex) {
			mostrarError("No se pudo modificar al alumno.", ex);
		} catch (DatosInvalidosException ex) {
		    JOptionPane.showMessageDialog(this, ex.getMessage(), "Fecha inválida",
		            JOptionPane.WARNING_MESSAGE);
		}
	}

	private void btnEliminarClick() {
		if (txtId.getText().isEmpty()) {
			JOptionPane.showMessageDialog(this, "Primero seleccioná un alumno de la lista o buscala por DNI.");
			return;
		}

		int respuesta = JOptionPane.showConfirmDialog(this,
				"¿Seguro que querés eliminar a " + txtApellido.getText() + ", " + txtNombre.getText() + "?",
				"Confirmar", JOptionPane.YES_NO_OPTION);

		if (respuesta != JOptionPane.YES_OPTION) {
			return;
		}
		try {
			alumnoService.eliminar(Integer.parseInt(txtId.getText()));

			JOptionPane.showMessageDialog(this, "Alumno eliminado.");
			limpiarCampos();
			cargarTabla();

		} catch (AccesoDatosException ex) {
			mostrarError("No se pudo eliminar al alumno.", ex);
		}
	}

	private void btnBuscarClick() {
		String dni = txtDni.getText().trim();
		if (dni.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Escribí un DNI para buscar.");
			txtDni.requestFocus();
			return;
		}
		try {
			Alumno alumno = alumnoService.buscarPorDni(dni);
	        if (alumno != null) {
	        	mostrarAlumno(alumno);
	        }else {
	            JOptionPane.showMessageDialog(this,
	                    "No hay ningun alumno con el DNI " + dni + ".");
	        }

		} catch (DatosInvalidosException ex) {
		    JOptionPane.showMessageDialog(this, ex.getMessage());
		    txtDni.requestFocus();
		} catch (AccesoDatosException ex) {
		    mostrarError("No se pudo realizar la búsqueda.", ex);
		}
	}

	private void filtrarCurso() {
	    String curso = txtCurso.getText().trim();
	    if (curso.isEmpty()) {
	        JOptionPane.showMessageDialog(this,
	                "Escribí un curso para buscar, por ejemplo 6-7.");
	        txtCurso.requestFocus();
	        return;
	    }
	    try {
	        List<Alumno> alumnos = alumnoService.filtrarPorCurso(curso);

	        if (alumnos.isEmpty()) {
	            JOptionPane.showMessageDialog(this,
	                    "No hay ningun alumno en el curso " + curso + ".");
	        } else {
	            mostrarEnTabla(alumnos);
	        }
	    } catch (DatosInvalidosException ex) {
	        JOptionPane.showMessageDialog(this, ex.getMessage());
	        txtCurso.requestFocus();
	    } catch (AccesoDatosException ex) {
	        mostrarError("No se pudo realizar la búsqueda.", ex);
	    }
	}

	private void tablaFilaSeleccionada() {
		int fila = tabla.getSelectedRow();
		if (fila == -1) {
			return;
		}
		DefaultTableModel modelo = modelo();
		txtId.setText(String.valueOf(modelo.getValueAt(fila, 0)));
		txtDni.setText(textoONada(modelo.getValueAt(fila, 1)));
		txtApellido.setText(textoONada(modelo.getValueAt(fila, 2)));
		txtNombre.setText(textoONada(modelo.getValueAt(fila, 3)));
		txtCurso.setText(textoONada(modelo.getValueAt(fila, 4)));
		txtFechaNac.setText(textoONada(modelo.getValueAt(fila, 5)));
		txtTelefono.setText(textoONada(modelo.getValueAt(fila, 6)));
		txtEmail.setText(textoONada(modelo.getValueAt(fila, 7)));
	}

	private String fechaATexto(LocalDate fecha) {
		return fecha == null ? "" : fecha.format(FORMATO_FECHA);
	}

	private String textoONada(Object valor) {
		return valor == null ? "" : valor.toString();
	}

	private void mostrarAlumno(Alumno a) {
		txtId.setText(String.valueOf(a.getId()));
		txtDni.setText(a.getDni());
		txtNombre.setText(a.getNombre());
		txtApellido.setText(a.getApellido());
		txtCurso.setText(a.getCurso());
		txtFechaNac.setText(fechaATexto(a.getFechaNacimiento()));
		txtTelefono.setText(textoONada(a.getTelefono()));
		txtEmail.setText(textoONada(a.getEmail()));
	}

	private Alumno leerFormulario() {
		Alumno a = new Alumno();
		a.setDni(txtDni.getText().trim());
		a.setNombre(txtNombre.getText().trim());
		a.setApellido(txtApellido.getText().trim());
		a.setCurso(txtCurso.getText().trim());
		a.setTelefono(txtTelefono.getText().trim());
		a.setEmail(txtEmail.getText().trim());

		try {
			alumnoService.validar(a);
		} catch (DatosInvalidosException ex) {
			JOptionPane.showMessageDialog(this, ex.getMessage());
			return null;
		}

		String fecha = txtFechaNac.getText().trim();
		if (!fecha.isEmpty()) {
			try {
				a.setFechaNacimiento(LocalDate.parse(fecha, FORMATO_FECHA));
			} catch (DateTimeParseException ex) {
				JOptionPane.showMessageDialog(this,
						"La fecha debe tener el formato dd/mm/aaaa, por ejemplo 21/10/2008.");
				txtFechaNac.requestFocus();
				return null;
			}
		}
		return a;
	}

	private void limpiarCampos() {
		txtId.setText("");
		txtDni.setText("");
		txtNombre.setText("");
		txtApellido.setText("");
		txtCurso.setText("");
		txtFechaNac.setText("");
		txtTelefono.setText("");
		txtEmail.setText("");
		tabla.clearSelection();
		txtDni.requestFocus();
	}

	private void mostrarError(String mensaje, AccesoDatosException ex) {
		JOptionPane.showMessageDialog(this,
				mensaje + "\n\nDetalle: " + ex.getMessage() + "\nCódigo de error: " + ex.getCodigoError(),
				"Error de base de datos", JOptionPane.ERROR_MESSAGE);
	}
}
