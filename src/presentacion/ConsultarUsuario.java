package presentacion;

import logica.IControladorUsuario;
import datatypes.DTUsuario;
import datatypes.DTMedico;
import datatypes.DTPaciente;

import javax.swing.JInternalFrame;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import java.awt.event.ActionEvent;

public class ConsultarUsuario extends JInternalFrame {
	private IControladorUsuario controladorU;
	
    private JTextField textFieldNombre;
    private JTextField textFieldApellido;
    private JTextField textFieldTipo;
    private JTextField textFieldCorreo;
    private JTextField textFieldRegistro;
    private JTextField textFieldLicencia;
    private JTextField textFieldCosto;
    private JTextField textFieldWeb;
    private JLabel lblCorreo;
    private JLabel lblEspecialidad;
    private JLabel lblRegistro;
    private JLabel lblLicencia;
    private JLabel lblNombre;
    private JLabel lblApellido;
    private JLabel lblTipo;
    private JLabel lblConsulta;
    private JList<String> listaConsultas;
    private JLabel lblInfoUsuario;
    private JLabel lblCosto;
    private JLabel lblWeb;
    private JList<String> listaEspecialidad;
    
    
    public ConsultarUsuario(IControladorUsuario icu){
    	controladorU = icu;
    	
    	setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setClosable(true);
        setTitle("Consultar un Usuario");
        setBounds(30, 30, 400, 280);
        getContentPane().setLayout(null);
        
        
        lblInfoUsuario = new JLabel("Información de Usuario");
        lblInfoUsuario.setBounds(165, 17, 180, 14);
        getContentPane().add(lblInfoUsuario);
        
        
        //NOMBRE
        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(10, 61, 65, 14);
        getContentPane().add(lblNombre);

        textFieldNombre = new JTextField();
        textFieldNombre.setEditable(false);
        textFieldNombre.setBounds(110, 54, 271, 30);
        getContentPane().add(textFieldNombre);
        
        
        //APELLIDO
        lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(10, 103, 65, 14);
        getContentPane().add(lblApellido);
        
        textFieldApellido = new JTextField();
        textFieldApellido.setEditable(false);
        textFieldApellido.setBounds(110, 96, 271, 30);
        getContentPane().add(textFieldApellido);
        
        
        //CORREO
        lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(10, 144, 65, 14);
        getContentPane().add(lblCorreo);
        
        textFieldCorreo = new JTextField();
        textFieldCorreo.setEditable(false);
        textFieldCorreo.setBounds(110, 137, 271, 30);
        getContentPane().add(textFieldCorreo);
        
        
        //TIPO
        lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(10, 186, 65, 14);
        getContentPane().add(lblTipo);
        
        textFieldTipo = new JTextField();
        textFieldTipo.setEditable(false);
        textFieldTipo.setBounds(110, 179, 271, 30);
        getContentPane().add(textFieldTipo);
        
        
        //REGISTRO
        lblRegistro = new JLabel("Registro:");
        lblRegistro.setBounds(10, 228, 65, 14);
        getContentPane().add(lblRegistro);
        
        textFieldRegistro = new JTextField();
        textFieldRegistro.setEditable(false);
        textFieldRegistro.setBounds(110, 221, 271, 30);
        getContentPane().add(textFieldRegistro);
        
        
        //LICENCIA
        lblLicencia = new JLabel("Licencia");
        lblLicencia.setBounds(10, 270, 65, 14);
        getContentPane().add(lblLicencia);
        
        textFieldLicencia = new JTextField();
        textFieldLicencia.setEditable(false);
        textFieldLicencia.setBounds(110, 263, 271, 30);
        getContentPane().add(textFieldLicencia);
        
        
        //ESPECIALIDADES
        lblEspecialidad = new JLabel("Especialidades:");
        lblEspecialidad.setBounds(10, 312, 100, 14);
        getContentPane().add(lblEspecialidad);
         
        listaEspecialidad = new JList<String>();
        listaEspecialidad.setBounds(110, 305, 271, 30);
        getContentPane().add(listaEspecialidad);
        
        
        //COSTO
        lblCosto = new JLabel("Costo:");
        lblCosto.setBounds(10, 354, 65, 14);
        getContentPane().add(lblCosto);
        
        textFieldCosto = new JTextField();
        textFieldCosto.setEditable(false);
        textFieldCosto.setBounds(110, 347, 271, 30);
        getContentPane().add(textFieldCosto);
        
        
        //WEB
        lblWeb = new JLabel("Web:");
        lblWeb.setBounds(10, 396, 65, 14);
        getContentPane().add(lblWeb);
        
        textFieldWeb = new JTextField();
        textFieldWeb.setEditable(false);
        textFieldWeb.setBounds(110, 389, 271, 30);
        getContentPane().add(textFieldWeb);
        
        
        //CONSULTAS
        lblConsulta = new JLabel("Consultas:");
        lblConsulta.setBounds(10, 438, 65, 14);
        getContentPane().add(lblConsulta);
        
        listaConsultas = new JList<String>();
        listaConsultas.setBounds(110, 431, 271, 100);
        getContentPane().add(listaConsultas);
         	
    }
    
    
    
    private void limpiarFormulario() {
    	textFieldNombre.setText("");
    	textFieldApellido.setText("");
    	textFieldTipo.setText("");
    	textFieldCorreo.setText("");
    	textFieldRegistro.setText("");
    	textFieldLicencia.setText("");
    	textFieldCosto.setText("");
    	textFieldWeb.setText("");    	
    }
	
}