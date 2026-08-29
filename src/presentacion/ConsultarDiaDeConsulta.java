package presentacion;

import logica.IControladorDiaConsulta;
import datatypes.DTDiaConsulta;
import datatypes.DTConsulta;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.DefaultListModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import javax.swing.JComboBox;


public class ConsultarDiaDeConsulta extends JInternalFrame {
	private IControladorDiaConsulta controladorDC;
	
	private JComboBox<DTDiaConsulta> comboDiasConsulta;
	private JTextField textFieldNombre;
	private JTextField textFieldDescripcion;
	private JTextField textFieldDia;
	private JTextField textFieldHoraInicio;
	private JTextField textFieldCosto;
	private JLabel lblDiasConsulta;
	private JLabel lblNombre;
	private JLabel lblDescripcion;
	private JLabel lblDia;
	private JLabel lblHoraInicio;
	private JLabel lblCosto;
	private JLabel lblConsultas;
	private JList<DTConsulta> listConsultas;
	private DefaultListModel<DTConsulta> modeloConsultas;
	private JPanel panelContenido;
	
	
	public ConsultarDiaDeConsulta(IControladorDiaConsulta icd) {
		controladorDC = icd;
		
		setResizable(false);
		setIconifiable(true);
		setMaximizable(true);
		setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
		setClosable(true);
		setTitle("Consultar un Dia de Consulta");
		setBounds(30, 30, 450, 500);
		
		panelContenido = new JPanel();
		panelContenido.setLayout(null);
		
		getContentPane().add(panelContenido);
		
		
		//DIASCONSULTAS
		lblDiasConsulta = new JLabel("Dias de Consulta:");
		lblDiasConsulta.setBounds(10, 40, 180, 14);
		panelContenido.add(lblDiasConsulta);
		
		comboDiasConsulta = new JComboBox<DTDiaConsulta>();
		comboDiasConsulta.setBounds(110, 32, 271, 30);
		panelContenido.add(comboDiasConsulta);
		
		
		//NOMBRE
		lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(10, 103, 65, 14);
		panelContenido.add(lblNombre);
		
		textFieldNombre = new JTextField();
		textFieldNombre.setEditable(false);
		textFieldNombre.setBounds(110, 95, 271, 30);
		panelContenido.add(textFieldNombre);
		
		//DESCRIPCION
		lblDescripcion = new JLabel("Descripcion:");
		lblDescripcion.setBounds(10, 155, 80, 14);
		panelContenido.add(lblDescripcion);
		
		textFieldDescripcion = new JTextField();
		textFieldDescripcion.setEditable(false);
		textFieldDescripcion.setBounds(110, 147, 271, 30);
		panelContenido.add(textFieldDescripcion);
		
		//DIA
		lblDia = new JLabel("Dia:");
		lblDia.setBounds(10, 207, 65, 14);
		panelContenido.add(lblDia);
		
		textFieldDia = new JTextField();
		textFieldDia.setEditable(false);
		textFieldDia.setBounds(110, 199, 271, 30);
		panelContenido.add(textFieldDia);
		
		//HORAINICIO
		lblHoraInicio = new JLabel("Hora de Inicio:");
		lblHoraInicio.setBounds(10, 265, 80, 14);
		panelContenido.add(lblHoraInicio);
		
		textFieldHoraInicio = new JTextField();
		textFieldHoraInicio.setEditable(false);
		textFieldHoraInicio.setBounds(110, 257, 271, 30);
		panelContenido.add(textFieldHoraInicio);
		
		//COSTO
		lblCosto = new JLabel("Costo:");
		lblCosto.setBounds(10, 325, 36, 14);
		panelContenido.add(lblCosto);
		
		textFieldCosto = new JTextField();
		textFieldCosto.setEditable(false);
		textFieldCosto.setBounds(110, 317, 271, 30);
		panelContenido.add(textFieldCosto);
		
		//CONSULTAS
		lblConsultas = new JLabel("Consultas:");
		lblConsultas.setBounds(10, 370, 65, 14);
		panelContenido.add(lblConsultas);
		
		modeloConsultas = new DefaultListModel<DTConsulta>();
		listConsultas = new JList<DTConsulta>(modeloConsultas);
		JScrollPane scrollConsultas = new JScrollPane(listConsultas);
		scrollConsultas.setBounds(110, 369, 271, 80);
		panelContenido.add(scrollConsultas);
		
		
		//Listener de seleccionar un dia de consulta
		comboDiasConsulta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DTDiaConsulta dia = (DTDiaConsulta) comboDiasConsulta.getSelectedItem();
				if (dia == null) {
					limpiarCampos();
					return;
				}
				textFieldNombre.setText(dia.getNombre());
				textFieldDescripcion.setText(dia.getDescripcion());
				textFieldDia.setText(String.valueOf(dia.getDia()));
				textFieldHoraInicio.setText(String.valueOf(dia.getHoraInicio()));
				textFieldCosto.setText(String.valueOf(dia.getCosto()));
				
				modeloConsultas.removeAllElements();
				for (DTConsulta c : controladorDC.listarConsultasDiaConsulta(dia.getNombre())) {
					modeloConsultas.addElement(c);
				}
			}
		});
		
		
		//Listener de seleccionar una consulta
		listConsultas.addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				if (e.getValueIsAdjusting()) return;
				DTConsulta c = listConsultas.getSelectedValue();
				if (c == null) return;
				//abrir ConsultarConsulta con esta consulta c
			}
		});

	}
	
	public void cargarDias() {
		comboDiasConsulta.removeAllItems();
		for (DTDiaConsulta dtdc : controladorDC.listarDiasConsultas()) {
			comboDiasConsulta.addItem(dtdc);
		}
		comboDiasConsulta.setSelectedIndex(-1);
		limpiarCampos();
	}
	
	private void limpiarCampos() {
		textFieldNombre.setText("");
		textFieldDescripcion.setText("");
		textFieldDia.setText("");
		textFieldHoraInicio.setText("");
		textFieldCosto.setText("");
		modeloConsultas.removeAllElements();
	}
	
}