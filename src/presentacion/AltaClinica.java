package presentacion;

import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import logica.IControladorClinica;
import excepciones.ClinicaRepetidaException;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

@SuppressWarnings("serial")
public class AltaClinica extends JInternalFrame {
	private IControladorClinica ICC;
	
	private JLabel lblNombre;
	private JLabel lblDescripcion;
	private JLabel lblDireccion;
	private JLabel lblCostoTicketMedicamento;
	private JLabel lblCostoOrdenConsulta;
	private JLabel lblSitioWeb;
	
	private JTextField textFieldNombre;
	private JTextField textFieldDescripcion;
	private JTextField textFieldDireccion;
	private JTextField textFieldCostoTicketMedicamento;
	private JTextField textFieldCostoOrdenConsulta;
	private JTextField textFieldSitioWeb;
	
    private JButton btnAceptar;
    private JButton btnCancelar;
    
    
    public AltaClinica(IControladorClinica icc) {
    	this.ICC=icc;
        setTitle("Alta de Clinica");
        setIconifiable(true);
        setMaximizable(true);
        setClosable(true);
        setBounds(10, 40, 530, 370);
        getContentPane().setLayout(null);
        
        //Nombre:
        lblNombre= new JLabel("Nombre:");
        lblNombre.setBounds(20, 25, 120, 20);
        getContentPane().add(lblNombre);
        
        textFieldNombre= new JTextField();
        textFieldNombre.setBounds(240, 25, 240, 23);
        getContentPane().add(textFieldNombre);
        
        //Descripcion:
        lblDescripcion= new JLabel("Descripción:");
        lblDescripcion.setBounds(20, 65, 120, 20);
        getContentPane().add(lblDescripcion);
        
        textFieldDescripcion= new JTextField();
        textFieldDescripcion.setBounds(240, 65, 240, 23);
        getContentPane().add(textFieldDescripcion);
        
        //Direccion:
        lblDireccion= new JLabel("Dirección:");
        lblDireccion.setBounds(20, 105, 120, 20);
        getContentPane().add(lblDireccion);
        
        textFieldDireccion= new JTextField();
        textFieldDireccion.setBounds(240, 105, 240, 23);
        getContentPane().add(textFieldDireccion);
        
        //CostoTicket:
        lblCostoTicketMedicamento= new JLabel("Costo del ticket del Medicamento:");
        lblCostoTicketMedicamento.setBounds(20, 145, 225, 20);
        getContentPane().add(lblCostoTicketMedicamento);
        
        textFieldCostoTicketMedicamento= new JTextField();
        textFieldCostoTicketMedicamento.setBounds(240, 145, 240, 23);
        getContentPane().add(textFieldCostoTicketMedicamento);
        
        //CostoOrden:
        lblCostoOrdenConsulta= new JLabel("Costo de la orden de Consulta:");
        lblCostoOrdenConsulta.setBounds(20, 185, 180, 20);
        getContentPane().add(lblCostoOrdenConsulta);
        
        textFieldCostoOrdenConsulta= new JTextField();
        textFieldCostoOrdenConsulta.setBounds(240, 185, 240, 23);
        getContentPane().add(textFieldCostoOrdenConsulta);
        
        //SitioWeb:
        lblSitioWeb= new JLabel("Sitio Web (opcional) :");
        lblSitioWeb.setBounds(20, 225, 170, 20);
        getContentPane().add(lblSitioWeb);
        
        textFieldSitioWeb= new JTextField();
        textFieldSitioWeb.setBounds(240, 225, 240, 23);
        getContentPane().add(textFieldSitioWeb);
        
        //Aceptar:
        btnAceptar = new JButton("Aceptar");
        btnAceptar.setBounds(150, 300, 100, 23);
        
        btnAceptar.addActionListener(new ActionListener(){
        	public void actionPerformed(ActionEvent e) {
        		//obtengo los datos:
        		String nombre= textFieldNombre.getText();
        		String descripcion= textFieldDescripcion.getText();
        		String direccion= textFieldDireccion.getText();
        		String costoTicketTexto = textFieldCostoTicketMedicamento.getText(); //obtengo como texto y luego convierto a float
        		String costoOrdenTexto = textFieldCostoOrdenConsulta.getText(); //aca lo mismo
        		String Web= textFieldSitioWeb.getText();
        		//verifico que no falte lo necesario
        		if(nombre.isEmpty()||descripcion.isEmpty()||direccion.isEmpty()||costoTicketTexto.isEmpty()||costoOrdenTexto.isEmpty()) {
        			JOptionPane.showMessageDialog(AltaClinica.this,"Debe completar todos los campos obligatorios","Error",JOptionPane.ERROR_MESSAGE);
        			return;        			
        		}
        		else { 
        			try {
        				//convierto a float
            			float costoTicket= Float.parseFloat(costoTicketTexto.replace(",", "."));
            			float costoOrden= Float.parseFloat(costoOrdenTexto.replace(",", "."));
                		if(costoTicket<0 || costoOrden<0) {
                			JOptionPane.showMessageDialog(AltaClinica.this, "Debe Ingresar costos mayores o iguales a cero","Error" ,JOptionPane.ERROR_MESSAGE);
                			return;
                		}
        	        	ICC.altaClinica(nombre, descripcion, direccion, costoTicket, costoOrden, Web, null);
        	        	JOptionPane.showMessageDialog(AltaClinica.this,"La Clinica fue registrada con exito",
        	        		    "AltaClinica",JOptionPane.INFORMATION_MESSAGE);
        	        	limpiarCampos();
        	        	setVisible(false);
        	        	
        			}catch(ClinicaRepetidaException  ex){
        	        	JOptionPane.showMessageDialog(AltaClinica.this, "Ya existe una Clinica con ese nombre",
        	        			"Error",JOptionPane.ERROR_MESSAGE);
        	        	
        	        }
        			catch(NumberFormatException nf) {
        				JOptionPane.showMessageDialog(AltaClinica.this, "El formato del costo no es válido",
        	        			"Error",JOptionPane.ERROR_MESSAGE);
        			}
        		}        			
        	}
        });
        getContentPane().add(btnAceptar);
        
        
        
        
        //Cancelar:
        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(295, 300, 100, 23);
        
        btnCancelar.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		limpiarCampos();
        		setVisible(false);
        	}
        });
        getContentPane().add(btnCancelar);     
    }
    
  //Limpiar los campos de texto
  	public void limpiarCampos() {
  		textFieldNombre.setText("");
  		textFieldDescripcion.setText("");
  		textFieldDireccion.setText("");
  		textFieldCostoTicketMedicamento.setText("");
  		textFieldCostoOrdenConsulta.setText("");
  		textFieldSitioWeb.setText("");
  	}
  	
}
