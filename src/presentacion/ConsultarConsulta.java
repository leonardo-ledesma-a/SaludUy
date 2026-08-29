package presentacion;

import logica.IControladorDiaConsulta;
import datatypes.DTConsulta;
import datatypes.DTDiaConsulta;
import datatypes.DTReserva;
import datatypes.DTConsultaMedico;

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


public class ConsultarConsulta extends JInternalFrame {
	private IControladorDiaConsulta controladorDC;
	
	private JComboBox<DTDiaConsulta> comboDiasConsulta;
	private JTextField textFieldNombre;
	private JTextField textFieldMedico;
	private JTextField textFieldFecha;
	private JTextField textFieldNumSala;
	private JTextField textFieldNumDisp;
	private JTextField textFieldCosto;
	private JLabel lblDiasConsulta;
	private JLabel lblNombre;
	private JLabel lblMedico;
	private JLabel lblFecha;
	private JLabel lblNumSala;
	private JLabel lblNumDisp;
	private JLabel lblCosto;
	private JLabel lblReservas;
	private JLabel lblConsultas;
	private JComboBox<DTConsulta> comboConsultas;
	private JList<DTReserva> listReservas;
	private DefaultListModel<DTReserva> modeloReservas;
	private JPanel panelContenido;
	
	
	public ConsultarConsulta(IControladorDiaConsulta icd) {
		controladorDC = icd;
		
		setResizable(false);
		setIconifiable(true);
		setMaximizable(true);
		setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
		setClosable(true);
		setTitle("Consultar Consulta");
		setBounds(30, 30, 450, 620);
		
		panelContenido = new JPanel();
		panelContenido.setLayout(null);
		
		getContentPane().add(panelContenido);
		
		
		//DIASCONSULTAS
		lblDiasConsulta = new JLabel("Dias de Consulta:");
		lblDiasConsulta.setBounds(10, 40, 180, 14);
		panelContenido.add(lblDiasConsulta);
		
		comboDiasConsulta = new JComboBox<DTDiaConsulta>();
		comboDiasConsulta.setBounds(130, 32, 271, 30);
		panelContenido.add(comboDiasConsulta);
		
		
		//CONSULTAS
		lblConsultas = new JLabel("Consultas:");
		lblConsultas.setBounds(10, 104, 80, 14);
		panelContenido.add(lblConsultas);
		
		comboConsultas = new JComboBox<DTConsulta>();
		comboConsultas.setBounds(130, 96, 271, 30);
		panelContenido.add(comboConsultas);
		
		
		//NOMBRE
		lblNombre = new JLabel("Nombre:");
		lblNombre.setBounds(10, 236, 65, 14);
		panelContenido.add(lblNombre);
		
		textFieldNombre = new JTextField();
		textFieldNombre.setEditable(false);
		textFieldNombre.setBounds(130, 228, 271, 30);
		panelContenido.add(textFieldNombre);
		
		//MEDICO
		lblMedico =new JLabel("Medico:");
		lblMedico.setBounds(10, 166, 65, 14);
		panelContenido.add(lblMedico);
		
		textFieldMedico = new JTextField();
		textFieldMedico.setEditable(false);
		textFieldMedico.setBounds(130, 158, 271, 30);
		panelContenido.add(textFieldMedico);
		
		//FECHA
		lblFecha = new JLabel("Fecha:");
		lblFecha.setBounds(10, 300, 80, 14);
		panelContenido.add(lblFecha);
		
		textFieldFecha = new JTextField();
		textFieldFecha.setEditable(false);
		textFieldFecha.setBounds(130, 292, 271, 30);
		panelContenido.add(textFieldFecha);
		
		//NUMSALA
		lblNumSala = new JLabel("Número de Sala:");
		lblNumSala.setBounds(10, 341, 100, 14);
		panelContenido.add(lblNumSala);
		
		textFieldNumSala= new JTextField();
		textFieldNumSala.setEditable(false);
		textFieldNumSala.setBounds(130, 333, 271, 30);
		panelContenido.add(textFieldNumSala);
		
		//NUMDISP
		lblNumDisp = new JLabel("Números Disponibles:");
		lblNumDisp.setBounds(10, 382, 130, 14);
		panelContenido.add(lblNumDisp);
		
		textFieldNumDisp= new JTextField();
		textFieldNumDisp.setEditable(false);
		textFieldNumDisp.setBounds(130, 374, 271, 30);
		panelContenido.add(textFieldNumDisp);
		
		//COSTO
		lblCosto = new JLabel("Costo:");
		lblCosto.setBounds(10, 431, 36, 14);
		panelContenido.add(lblCosto);
		
		textFieldCosto = new JTextField();
		textFieldCosto.setEditable(false);
		textFieldCosto.setBounds(130, 423, 271, 30);
		panelContenido.add(textFieldCosto);
		
		//RESERVAS
		lblReservas = new JLabel("Reservas:");
		lblReservas.setBounds(10, 495, 65, 14);
		panelContenido.add(lblReservas);
		
		modeloReservas = new DefaultListModel<DTReserva>();
		listReservas= new JList<DTReserva>(modeloReservas);
		JScrollPane scrollReservas = new JScrollPane(listReservas);
		scrollReservas.setBounds(130, 479, 271, 80);
		panelContenido.add(scrollReservas);

		
		//Listener de seleccionar un dia de consulta
		comboDiasConsulta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				comboConsultas.removeAllItems();
				limpiarCampos();
				DTDiaConsulta dia = (DTDiaConsulta) comboDiasConsulta.getSelectedItem();
				if (dia == null) return;
				for (DTConsulta c : controladorDC.listarConsultasDiaConsulta(dia.getNombre())) {
					comboConsultas.addItem(c);
				}
				comboConsultas.setSelectedIndex(-1);
			}
		});
		
		
		//Listener de seleccionar una consulta
		comboConsultas.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DTConsulta c = (DTConsulta) comboConsultas.getSelectedItem();
				if (c == null) {
					limpiarCampos();
					return;
				}
				DTDiaConsulta dia = (DTDiaConsulta) comboDiasConsulta.getSelectedItem();
				if (dia == null) return;
				
				DTConsultaMedico detalle = controladorDC.seleccionarConsultaMedico(dia.getNombre(), c.getNombre());
				textFieldNombre.setText(detalle.getNombre());
				textFieldMedico.setText(detalle.getNombreMedico());
				textFieldFecha.setText(detalle.getFecha().toString());
				textFieldNumSala.setText(String.valueOf(detalle.getNumSala()));
				textFieldNumDisp.setText(String.valueOf(detalle.getNroDisp()));
				textFieldCosto.setText(String.valueOf(detalle.getCosto()));
				
				modeloReservas.removeAllElements();
				for (DTReserva r : detalle.getDTReservas()) {
					modeloReservas.addElement(r);
				}
			}
		});
		
		
		//Listener de seleccionar una reserva
		listReservas.addListSelectionListener(new ListSelectionListener(){
			public void valueChanged(ListSelectionEvent e) {
				if (e.getValueIsAdjusting()) return;
				DTReserva r = listReservas.getSelectedValue();
				if (r == null) return;
				//Abrir ConsularReservaDeConsulta con esta reserva r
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
		textFieldFecha.setText("");
		textFieldNumSala.setText("");
		textFieldNumDisp.setText("");
		textFieldCosto.setText("");
		textFieldMedico.setText("");
		modeloReservas.removeAllElements();
	}
	
}