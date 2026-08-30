package presentacion;

import datatypes.DTReserva;

import java.time.format.DateTimeFormatter;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JTextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class DetalleReserva extends JInternalFrame {
	private static final long serialVersionUID = 1L;

	private JTextField textFieldFecha;
	private JTextField textFieldNroPaciente;
	private JTextField textFieldCosto;
	private JTextField textFieldBeneficio;
	private JLabel lblFecha;
	private JLabel lblNroPaciente;
	private JLabel lblCosto;
	private JLabel lblBeneficio;
	private JButton btnCerrar;
	private JPanel panelContenido;


	public DetalleReserva() {
		setResizable(false);
		setIconifiable(true);
		setMaximizable(true);
		setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
		setClosable(true);
		setTitle("Detalle de la Reserva");
		setBounds(620, 140, 460, 250);

		panelContenido = new JPanel();
		panelContenido.setLayout(null);
		getContentPane().add(panelContenido);

		//FECHA
		lblFecha = new JLabel("Fecha: ");
		lblFecha.setBounds(20, 25, 140, 20);
		panelContenido.add(lblFecha);

		textFieldFecha = new JTextField();
		textFieldFecha.setEditable(false);
		textFieldFecha.setBounds(170, 23, 250, 25);
		panelContenido.add(textFieldFecha);

		//NUROPACIENTE
		lblNroPaciente = new JLabel("Número de Paciente: ");
		lblNroPaciente.setBounds(20, 65, 140, 20);
		panelContenido.add(lblNroPaciente);

		textFieldNroPaciente = new JTextField();
		textFieldNroPaciente.setEditable(false);
		textFieldNroPaciente.setBounds(170, 63, 250, 25);
		panelContenido.add(textFieldNroPaciente);

		//COSTO
		lblCosto = new JLabel("Costo: ");
		lblCosto.setBounds(20, 105, 140, 20);
		panelContenido.add(lblCosto);

		textFieldCosto = new JTextField();
		textFieldCosto.setEditable(false);
		textFieldCosto.setBounds(170, 103, 250, 25);
		panelContenido.add(textFieldCosto);

		//USABENEFICIO
		lblBeneficio = new JLabel("Usa Beneficio: ");
		lblBeneficio.setBounds(20, 145, 140, 20);
		panelContenido.add(lblBeneficio);

		textFieldBeneficio = new JTextField();
		textFieldBeneficio.setEditable(false);
		textFieldBeneficio.setBounds(170, 143, 250, 25);
		panelContenido.add(textFieldBeneficio);

		//CERRAR
		btnCerrar = new JButton("Cerrar");
		btnCerrar.setBounds(310, 182, 110, 25);
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
			}
		});
		panelContenido.add(btnCerrar);
	}


	public void mostrarReserva(DTReserva r) {
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		textFieldFecha.setText(r.getFecha().format(formato));
		textFieldNroPaciente.setText(String.valueOf(r.getNroPaciente()));
		textFieldCosto.setText("$" + r.getCosto());
		textFieldBeneficio.setText(r.getUsaBeneficio() ? "Si" : "No");
	}
}