package presentacion;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import logica.IControladorClinica;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import datatypes.DTClinica;


public class ConsultarClinica extends JInternalFrame{
	private static final long serialVersionUID = 1L;
	private IControladorClinica ICC;
	
	private JLabel lblClinica;
	private JComboBox<String>clinicas;
	private JButton btnConsultar;
	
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
        setBounds(10, 40, 500, 340);
        getContentPane().setLayout(null);
		
		//Clinincas:
		lblClinica=new JLabel("Clinica:");
		lblClinica.setBounds(20, 25, 120, 20);
		getContentPane().add(lblClinica);
		
		clinicas= new JComboBox<String>();
		clinicas.setBounds(150, 25, 240, 23);
		getContentPane().add(clinicas);
		
		btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(10, 65, 120, 20);
		
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//obtengo clinica selecc
				String nombreClinica = (String) clinicas.getSelectedItem();

				DTClinica clinica = ICC.seleccionarClinica(nombreClinica);
				
				//verifico que este seleccionada una clinica
				if(clinica==null) {
					JOptionPane.showMessageDialog(ConsultarClinica.this, "Debe seleccionar una Clinica",
							"Error",JOptionPane.ERROR_MESSAGE); //ERROR MESSAGE UNA EQUIS
					return;
				}
				JOptionPane.showMessageDialog(ConsultarClinica.this, "Nombre: "+ clinica.getNombre()+"\nDescripcion: "+ clinica.getDescripcion()+
				"\nDireccion: "+ clinica.getDireccion()+ "\nSitioWeb: "+ clinica.getSitioWeb()+ "\nCosto del Ticket: "+ clinica.getCostoTicket()+
				"\nCosto de Consulta: "+ clinica.getCostoConsulta(),
				"Consulta Clinica",JOptionPane.INFORMATION_MESSAGE); //INFORMATION MESSAGE SALE UN TICK
				
			}
			
		});
		getContentPane().add(btnConsultar);

	
	}
		
	

}
