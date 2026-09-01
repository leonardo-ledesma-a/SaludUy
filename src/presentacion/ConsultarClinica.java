package presentacion;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JInternalFrame;

import logica.IControladorClinica;
import datatypes.DTClinica;
import datatypes.DTConsulta;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConsultarClinica extends JInternalFrame{
	private static final long serialVersionUID = 1L;
	private IControladorClinica ICC;
	
	private JLabel lblClinica;
	private JComboBox<String>clinicas;
	private JButton btnConsultar;
	private JButton btnCerrar;
	
	private DetalleClinica ventanaDetalleClinica; 
	
	public void cargarClinicas() {
	    clinicas.removeAllItems();

	    for (String nombre : ICC.listarNombreClinicas()) {
	        clinicas.addItem(nombre);
	    }
	    clinicas.setSelectedIndex(-1);
	}
	public ConsultarClinica(IControladorClinica icc) {
		this.ICC=icc;
		
        setTitle("Consultar Clinica");
        setIconifiable(true);
        setMaximizable(true);
        setClosable(true);
        setBounds(10, 40, 450, 140);
        getContentPane().setLayout(null);
		
		//Clinincas:
		lblClinica=new JLabel("Clinica:");
		lblClinica.setBounds(20, 25, 120, 20);
		getContentPane().add(lblClinica);
		
		clinicas= new JComboBox<String>();
		clinicas.setBounds(150, 25, 240, 23);
		getContentPane().add(clinicas);
		
		btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(10, 65, 120, 25);
		
		//CERRAR
		btnCerrar = new JButton("Cerrar");
		btnCerrar.setBounds(280, 65, 110, 25);
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
			}
		});
		getContentPane().add(btnCerrar);
		
		btnConsultar.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        String nombreClinica = (String) clinicas.getSelectedItem();

		        if (nombreClinica == null) {
		        	JOptionPane.showMessageDialog(ConsultarClinica.this,"Debe seleccionar una Clinica","Error",JOptionPane.WARNING_MESSAGE);
		            return;
		        }

		        DTClinica clinica = ICC.seleccionarClinica(nombreClinica);

		        ventanaDetalleClinica.mostrarClinica(clinica);
		        ventanaDetalleClinica.setVisible(true);
		        ventanaDetalleClinica.toFront();
		    }
		});
		getContentPane().add(btnConsultar);

	
	}
		
	public void setVentanaDetalleClinica(DetalleClinica c) {
		this.ventanaDetalleClinica= c;
	}

}
