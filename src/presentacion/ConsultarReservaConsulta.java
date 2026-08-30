package presentacion;

import logica.IControladorUsuario;
import datatypes.DTReserva;
import datatypes.DTUsuario;

import java.time.format.DateTimeFormatter;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;


public class ConsultarReservaConsulta extends JInternalFrame {
	private static final long serialVersionUID = 1L;
	private IControladorUsuario controladorU;
	private DetalleReserva ventanaDetalleRes;
	
	private JComboBox<DTUsuario> comboPacientes;
	private JComboBox<DTReserva> comboReservas;
	private JLabel lblPacientes;
	private JLabel lblReservas;
	private JButton btnConsultarPaciente;
	private JButton btnConsultarReserva;
	private JButton btnCerrar;
	private JPanel panelContenido;
	
	
	public ConsultarReservaConsulta(IControladorUsuario icu) {
		controladorU = icu;
		
		setResizable(false);
		setIconifiable(true);
		setMaximizable(true);
		setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
		setClosable(true);
		setTitle("Consultar una Reserva de Consulta");
		setBounds(30, 30, 450, 250);
		
		panelContenido = new JPanel();
		panelContenido.setLayout(null);
		getContentPane().add(panelContenido);
		
		
		//PACIENTE
		lblPacientes = new JLabel("Paciente:");
		lblPacientes.setBounds(20, 30, 110, 20);
		panelContenido.add(lblPacientes);
		
		comboPacientes= new JComboBox<DTUsuario>();
		comboPacientes.setBounds(140, 28, 250, 25);
		panelContenido.add(comboPacientes);
		
		btnConsultarPaciente = new JButton("Consultar");
		btnConsultarPaciente.setBounds(20, 62, 110, 25);
		panelContenido.add(btnConsultarPaciente);
		
		
		//RESERVAS
		lblReservas = new JLabel("Reserva:");
		lblReservas.setBounds(20, 110, 110, 20);
		panelContenido.add(lblReservas);
		
		comboReservas= new JComboBox<DTReserva>();
		comboReservas.setBounds(140, 108, 250, 25);
		comboReservas.setEnabled(false);
		panelContenido.add(comboReservas);
		
		btnConsultarReserva = new JButton("Consultar");
		btnConsultarReserva.setBounds(20, 145, 110, 25);
		btnConsultarReserva.setEnabled(false);
		panelContenido.add(btnConsultarReserva);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.setBounds(282, 144, 110, 25);
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
			}
		});
		panelContenido.add(btnCerrar);
		
		
	    btnConsultarPaciente.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	        	DTUsuario u = (DTUsuario) comboPacientes.getSelectedItem();
	        	//se fija si se selecciona algún paciente, y si no tira un mensaje
	        	if (u == null) {
	        		JOptionPane.showMessageDialog(ConsultarReservaConsulta.this,
		                    "Debe seleccionar Paciente", "Error", JOptionPane.WARNING_MESSAGE);
		                return;
	        	}
	            comboReservas.removeAllItems();
	            for (DTReserva r : controladorU.listarReservas(u.getNickname())) {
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
	            //se fija si selecciona una reserva y si no tira un mensaje
	            if (r == null) {
	            	JOptionPane.showMessageDialog(ConsultarReservaConsulta.this,
		                    "Debe seleccionar una Reserva", "Error", JOptionPane.WARNING_MESSAGE);
		                return;
	            }
	            ventanaDetalleRes.mostrarReserva(r);
	            ventanaDetalleRes.setVisible(true);
	            ventanaDetalleRes.toFront();
	            }
	    });
	}
	   
	public void setVentanaDetalleRes(DetalleReserva v) {
		this.ventanaDetalleRes = v;
	}
	
	//funcion
	public void mostrarDetalleReserva(java.awt.Component padre, DTReserva r) {
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String msg = "Fecha: " + r.getFecha().format(formato) + "\nNúmero de Paciente: " + r.getNroPaciente() + 
				"\nCosto: $" + r.getCosto() + "\nUsa beneficio: " + (r.getUsaBeneficio() ? "Si" : "No");
		JOptionPane.showMessageDialog(padre, msg, "Reserva", JOptionPane.INFORMATION_MESSAGE);
	}
	
	
	public void cargarPacientes() {
	    comboPacientes.removeAllItems();
	    for (DTUsuario u : controladorU.listarPacientes()) {
	        comboPacientes.addItem(u);
	    }
	    comboPacientes.setSelectedIndex(-1);
	    comboReservas.removeAllItems();
	    comboReservas.setEnabled(false);
	    btnConsultarReserva.setEnabled(false);
	}

	
}