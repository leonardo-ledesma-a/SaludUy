package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class DetalleBeneficioAnual extends JInternalFrame{
	
	private JPanel panelContenido;
	private JLabel lblAnio;
	private JLabel lblCantMed;
	private JLabel lblCantCons;
	private JTextField textFieldAnio;
	private JTextField textFieldCantMed;
	private JTextField textFieldCantCons;
	

	public DetalleBeneficioAnual() {
		
		setResizable(false);
		setIconifiable(true);
		setMaximizable(true);
		setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
		setClosable(true);
		setTitle("Detalle del Beneficio Anual");
		setBounds(560, 100, 450, 450);

		panelContenido = new JPanel();
		panelContenido.setLayout(null);
		getContentPane().add(panelContenido);

		//AÑO
		lblAnio = new JLabel("Año: ");
		lblAnio.setBounds(20, 25, 140, 20);
		panelContenido.add(lblAnio);

		textFieldAnio = new JTextField();
		textFieldAnio.setEditable(false);
		textFieldAnio.setBounds(170, 23, 250, 25);
		panelContenido.add(textFieldAnio);

		//CANT MEDICAMENTOS
		lblCantMed = new JLabel("Medico: ");
		lblCantMed.setBounds(20, 65, 140, 20);
		panelContenido.add(lblCantMed);

		textFieldCantMed= new JTextField();
		textFieldCantMed.setEditable(false);
		textFieldCantMed.setBounds(170, 63, 250, 25);
		panelContenido.add(textFieldCantMed);

		//CANT CONS
		lblCantCons = new JLabel("Fecha: ");
		lblCantCons.setBounds(20, 105, 140, 20);
		panelContenido.add(lblCantCons);

		textFieldCantCons = new JTextField();
		textFieldCantCons.setEditable(false);
		textFieldCantCons.setBounds(170, 103, 250, 25);
		panelContenido.add(textFieldCantCons);


	}
}
