package presentacion;

import logica.IControladorDiaConsulta;
import datatypes.DTConsulta;
import datatypes.DTDiaConsulta;
import datatypes.DTReserva;
import datatypes.DTConsultaMedico;

import java.time.format.DateTimeFormatter;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class ConsultarConsulta extends JInternalFrame {
	private static final long serialVersionUID = 1L;
	private IControladorDiaConsulta controladorDC;
	private DetalleConsulta ventanaDetalleCons;
	private DetalleReserva ventanaDetalleRes;
	
	private JComboBox<DTDiaConsulta> comboDiasConsulta;
	private JComboBox<DTConsulta> comboConsultas;
	private JComboBox<DTReserva> comboReservas;
	private JLabel lblDiasConsulta;
	private JLabel lblReservas;
	private JLabel lblConsultas;
	private JButton btnConsultarDia;
	private JButton btnConsultarConsulta;
	private JButton btnConsultarReserva;
	private JButton btnCerrar;
	private JPanel panelContenido;
	
	
	public ConsultarConsulta(IControladorDiaConsulta icd) {
		controladorDC = icd;
		
		setResizable(false);
		setIconifiable(true);
		setMaximizable(true);
		setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
		setClosable(true);
		setTitle("Consultar una Consulta");
		setBounds(30, 30, 450, 350);
		
		panelContenido = new JPanel();
		panelContenido.setLayout(null);
		getContentPane().add(panelContenido);
		
		
		//DIASCONSULTAS
		lblDiasConsulta = new JLabel("Dias de Consulta:");
		lblDiasConsulta.setBounds(20, 30, 110, 20);
		panelContenido.add(lblDiasConsulta);
		
		comboDiasConsulta = new JComboBox<DTDiaConsulta>();
		comboDiasConsulta.setBounds(140, 28, 250, 25);
		panelContenido.add(comboDiasConsulta);
		
		btnConsultarDia = new JButton("Consultar");
		btnConsultarDia.setBounds(20, 62, 110, 25);
		panelContenido.add(btnConsultarDia);
		
		//CONSULTAS
		lblConsultas = new JLabel("Consultas:");
		lblConsultas.setBounds(20, 110, 110, 20);
		panelContenido.add(lblConsultas);
		
		comboConsultas = new JComboBox<DTConsulta>();
		comboConsultas.setBounds(140, 108, 250, 25);
		comboConsultas.setEnabled(false);
		panelContenido.add(comboConsultas);
		
		btnConsultarConsulta = new JButton("Consultar");
		btnConsultarConsulta.setBounds(20, 142, 110, 25);
		btnConsultarConsulta.setEnabled(false);
		panelContenido.add(btnConsultarConsulta);
		
		
		
		//RESERVAS
		lblReservas = new JLabel("Reserva:");
		lblReservas.setBounds(20, 190, 110, 20);
		panelContenido.add(lblReservas);
		
		comboReservas = new JComboBox<DTReserva>();
		comboReservas.setBounds(140, 188, 250, 25);
		comboReservas.setEnabled(false);
		panelContenido.add(comboReservas);
		
		btnConsultarReserva = new JButton("Consultar");
		btnConsultarReserva.setBounds(20, 222, 110, 25);
		btnConsultarReserva.setEnabled(false);
		panelContenido.add(btnConsultarReserva);
		
		//CERRAR
		btnCerrar = new JButton("Cerrar");
		btnCerrar.setBounds(280, 222, 110, 25);
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
			}
		});
		panelContenido.add(btnCerrar);

		
		btnConsultarDia.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DTDiaConsulta dia = (DTDiaConsulta) comboDiasConsulta.getSelectedItem();
				//se fija si selecciona un dia de consulta y sino tira un mensaje
				if (dia == null) {
					JOptionPane.showMessageDialog(ConsultarConsulta.this, "Debe seleccionar un día de consulta", "Error", JOptionPane.WARNING_MESSAGE);
					return;
				}
				comboConsultas.removeAllItems();
				for (DTConsulta c : controladorDC.listarConsultasDiaConsulta(dia.getNombre())) {
					comboConsultas.addItem(c);
				}
				comboConsultas.setSelectedIndex(-1);
				comboConsultas.setEnabled(true);
				btnConsultarConsulta.setEnabled(true);
			}
		});
		
		
		btnConsultarConsulta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DTConsulta c = (DTConsulta) comboConsultas.getSelectedItem();
				//se fija si selecciona una consulta y sino tira un mensaje
				if (c == null) {
					JOptionPane.showMessageDialog(ConsultarConsulta.this, "Debe seleccionar una consulta", "Error", JOptionPane.WARNING_MESSAGE);
					return;
				}
				DTDiaConsulta dia = (DTDiaConsulta) comboDiasConsulta.getSelectedItem();
				DTConsultaMedico detalle = controladorDC.seleccionarConsultaMedico(dia.getNombre(), c.getNombre());
				ventanaDetalleCons.mostrarConsulta(detalle);
				ventanaDetalleCons.setVisible(true);
				ventanaDetalleCons.toFront();
				
				
				comboReservas.removeAllItems();
				for (DTReserva r : detalle.getDTReservas()) {
					comboReservas.addItem(r);
				}
				comboReservas.setSelectedIndex(-1);
				comboReservas.setEnabled(true);
				btnConsultarReserva.setEnabled(true);
			}
		});
		
		
		btnConsultarReserva.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DTReserva r = (DTReserva) comboReservas.getSelectedItem();
				//se fija si selecciona un reserva y sino tira un mensaje
				if (r == null) {
					JOptionPane.showMessageDialog(ConsultarConsulta.this, "Debe seleccionar una reserva", "Error", JOptionPane.WARNING_MESSAGE);
					return;
				}
				ventanaDetalleRes.mostrarReserva(r);
				ventanaDetalleRes.setVisible(true);
				ventanaDetalleRes.toFront();
			}
		});
		
	}
	
	public void setVentanaDetalleCons(DetalleConsulta v) {
		this.ventanaDetalleCons = v;
	}
	
	public void setVentanaDetalleRes(DetalleReserva v) {
		this.ventanaDetalleRes = v;
	}
	
	
	
	public void mostrarDetalleConsulta(java.awt.Component padre, DTConsultaMedico detalle) {
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String msg = "Nombre: " + detalle.getNombre() + "\nMedico: " + detalle.getNombreMedico() + "\nFecha: " + detalle.getFecha().format(formato) +
				"\nNúmero de Sala: " + detalle.getNumSala() + "\nNúmeros Disponibles: " + detalle.getNroDisp() + "\nCosto: $" + detalle.getCosto();
		JOptionPane.showMessageDialog(padre, msg, "Consulta", JOptionPane.INFORMATION_MESSAGE);
	}
	
	public void cargarDias() {
		comboDiasConsulta.removeAllItems();
		
		//Para que los días de consulta se muestren en el orden de la semana
		List<DTDiaConsulta> dias = new ArrayList<>(controladorDC.listarDiasConsultas());
		dias.sort(Comparator.comparing(DTDiaConsulta::getDia));
		
		for (DTDiaConsulta dtdc : dias) {
			comboDiasConsulta.addItem(dtdc);
		}
		comboDiasConsulta.setSelectedIndex(-1);
		comboConsultas.removeAllItems();
		comboConsultas.setEnabled(false);
		btnConsultarConsulta.setEnabled(false);
		comboReservas.removeAllItems();
		comboReservas.setEnabled(false);
		btnConsultarReserva.setEnabled(false);
	}
	
	
}