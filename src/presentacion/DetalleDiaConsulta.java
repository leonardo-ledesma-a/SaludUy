package presentacion;

import datatypes.DTDiaConsulta;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class DetalleDiaConsulta extends JInternalFrame {
	private static final long serialVersionUID = 1L;
	
	private JTextField textFieldNombre;
	private JTextField textFieldDescripcion;
	private JTextField textFieldDia;
	private JTextField textFieldHoraInicio;
	private JTextField textFieldCosto;
	private JLabel lblNombre;
	private JLabel lblDescripcion;
	private JLabel lblDia;
	private JLabel lblHoraInicio;
	private JLabel lblCosto;
	private JButton btnCerrar;
	private JPanel panelContenido;
	
	
	public DetalleDiaConsulta() {
		setResizable(false);
		setIconifiable(true);
		setMaximizable(true);
		setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
		setClosable(true);
		setTitle("Detalle del Día de Consulta");
		setBounds(500, 100, 450, 290);
		
		panelContenido = new JPanel(); 
		panelContenido.setLayout(null);
		getContentPane().add(panelContenido);
		
		//NOMBRE
		lblNombre = new JLabel("Nombre: ");
		lblNombre.setBounds(20, 25, 110, 20);
		panelContenido.add(lblNombre);
		
		textFieldNombre = new JTextField();
		textFieldNombre.setEditable(false);
		textFieldNombre.setBounds(140, 23, 250, 25);
		panelContenido.add(textFieldNombre);
		
		//DESCRIPCION
		lblDescripcion = new JLabel("Descripcion: ");
		lblDescripcion.setBounds(20, 65, 110, 20);
		panelContenido.add(lblDescripcion);
		
		textFieldDescripcion = new JTextField();
		textFieldDescripcion.setEditable(false);
		textFieldDescripcion.setBounds(140, 63, 250, 25);
		panelContenido.add(textFieldDescripcion);
		
		//DIA
		lblDia = new JLabel("Dia: ");
		lblDia.setBounds(20, 105, 110, 20);
		panelContenido.add(lblDia);
		
		textFieldDia = new JTextField();
		textFieldDia.setEditable(false);
		textFieldDia.setBounds(140, 103, 250, 25);
		panelContenido.add(textFieldDia);
		
		//HORAINICIO
		lblHoraInicio = new JLabel("Hora de Inicio: ");
		lblHoraInicio.setBounds(20, 145, 110, 20);
		panelContenido.add(lblHoraInicio);
		
		textFieldHoraInicio = new JTextField();
		textFieldHoraInicio.setEditable(false);
		textFieldHoraInicio.setBounds(140, 143, 250, 25);
		panelContenido.add(textFieldHoraInicio);
		
		//COSTO
		lblCosto = new JLabel("Costo: ");
		lblCosto.setBounds(20, 185, 110, 20);
		panelContenido.add(lblCosto);
		
		textFieldCosto = new JTextField();
		textFieldCosto.setEditable(false);
		textFieldCosto.setBounds(140, 183, 250, 25);
		panelContenido.add(textFieldCosto);
		
		//CERRAR
		btnCerrar = new JButton("Cerrar");
		btnCerrar.setBounds(280, 222, 110, 25);
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
			}
		});
		panelContenido.add(btnCerrar);
	}
	
	public void mostrarDia(DTDiaConsulta dia) {
		textFieldNombre.setText(dia.getNombre());
		textFieldDescripcion.setText(dia.getDescripcion());
		textFieldDia.setText(String.valueOf(dia.getDia()));
		textFieldHoraInicio.setText(String.valueOf(dia.getHoraInicio()));
		textFieldCosto.setText("$" + dia.getCosto());
	}
}