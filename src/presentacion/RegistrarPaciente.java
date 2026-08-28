package presentacion;

import javax.swing.JInternalFrame;

import java.util.Date;

import excepciones.UsuarioRepetidoException;
import logica.IControladorUsuario;

import javax.swing.JFormattedTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.GridBagLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;
import java.awt.event.ActionEvent;

public class RegistrarPaciente extends JInternalFrame {
	
	private IControladorUsuario controlUsr;
	
	private JTextField textFieldNick;
    private JTextField textFieldNombre;
    private JTextField textFieldApellido;
    private JTextField textFieldCorreo;
    private JTextField textFieldCI;
    private JTextField textFieldAntecedentes;
    private JFormattedTextField textFieldFecha; 
    
    private JLabel lblOpcional;
    private JLabel lblIngreseTitulo;
    private JLabel lblIngreseNick;
    private JLabel lblIngreseNombre;
    private JLabel lblIngreseApellido;
    private JLabel lblIngreseCorreo;
    private JLabel lblIngreseFecha;
    private JLabel lblIngreseCi;
    private JLabel lblIngreseAntecedentes;
    private JButton btnAceptar;
    private JButton btnCancelar;
    
    
    
   
    
    public RegistrarPaciente(IControladorUsuario icu) {
        // Se inicializa con el controlador de usuarios
        controlUsr = icu;

        // Propiedades del JInternalFrame como dimensión, posición dentro del frame,
        // etc.
        setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Registrar un Paciente");
        setBounds(10, 40, 575, 430);
        
        GridBagLayout gridBagLayout = new GridBagLayout();
        gridBagLayout.columnWidths = new int[] { 100, 120, 120, 0, 0, 0 };
        gridBagLayout.rowHeights = new int[] { 30, 30, 30, 30, 30, 30, 30, 30, 30};
        gridBagLayout.columnWeights = new double[] { 0.5, 0.5, 0.5, 0.5, Double.MIN_VALUE };
        gridBagLayout.rowWeights = new double[] { 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, Double.MIN_VALUE };
        getContentPane().setLayout(gridBagLayout);
        
        lblIngreseTitulo = new JLabel("Datos del Paciente:");
        lblIngreseTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        GridBagConstraints gbc_lblIngreseTitulo = new GridBagConstraints();
        gbc_lblIngreseTitulo.fill = GridBagConstraints.BOTH;
        gbc_lblIngreseTitulo.insets = new Insets(10, 10, 20, 10);
        gbc_lblIngreseTitulo.gridwidth = 2; 
        gbc_lblIngreseTitulo.gridx = 1;
        gbc_lblIngreseTitulo.gridy = 0;
        getContentPane().add(lblIngreseTitulo, gbc_lblIngreseTitulo);
        
        //Nick
        
        lblIngreseNick = new JLabel("Nickname:");
        lblIngreseNick.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblIngreseNick = new GridBagConstraints();
        gbc_lblIngreseNick.fill = GridBagConstraints.BOTH;
        gbc_lblIngreseNick.insets = new Insets(0, 0, 5, 5);
        gbc_lblIngreseNick.gridx = 0;
        gbc_lblIngreseNick.gridy = 1;
        getContentPane().add(lblIngreseNick, gbc_lblIngreseNick);
        
        textFieldNick = new JTextField();
        GridBagConstraints gbc_textFieldNick = new GridBagConstraints();
        gbc_textFieldNick.gridwidth = 2;
        gbc_textFieldNick.fill = GridBagConstraints.BOTH;
        gbc_textFieldNick.insets = new Insets(0, 0, 5, 0);
        gbc_textFieldNick.gridx = 1;
        gbc_textFieldNick.gridy = 1;
        getContentPane().add(textFieldNick, gbc_textFieldNick);
        textFieldNick.setColumns(10);
        
        //Nombre
        
        lblIngreseNombre = new JLabel("Nombre:");
        lblIngreseNombre.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblIngreseNombre = new GridBagConstraints();
        gbc_lblIngreseNombre.fill = GridBagConstraints.BOTH;
        gbc_lblIngreseNombre.insets = new Insets(0, 0, 5, 5);
        gbc_lblIngreseNombre.gridx = 0;
        gbc_lblIngreseNombre.gridy = 2;
        getContentPane().add(lblIngreseNombre, gbc_lblIngreseNombre);
        
        textFieldNombre = new JTextField();
        GridBagConstraints gbc_textFieldNombre = new GridBagConstraints();
        gbc_textFieldNombre.gridwidth = 2;
        gbc_textFieldNombre.fill = GridBagConstraints.BOTH;
        gbc_textFieldNombre.insets = new Insets(0, 0, 5, 0);
        gbc_textFieldNombre.gridx = 1;
        gbc_textFieldNombre.gridy = 2;
        getContentPane().add(textFieldNombre, gbc_textFieldNombre);
        textFieldNick.setColumns(10);
        
        //Apellido
        
        lblIngreseApellido = new JLabel("Apellido:");
        lblIngreseApellido.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblIngreseApellido = new GridBagConstraints();
        gbc_lblIngreseApellido.fill = GridBagConstraints.BOTH;
        gbc_lblIngreseApellido.insets = new Insets(0, 0, 5, 5);
        gbc_lblIngreseApellido.gridx = 0;
        gbc_lblIngreseApellido.gridy = 3;
        getContentPane().add(lblIngreseApellido, gbc_lblIngreseApellido);
        
        textFieldApellido = new JTextField();
        GridBagConstraints gbc_textFieldApellido= new GridBagConstraints();
        gbc_textFieldApellido.gridwidth = 2;
        gbc_textFieldApellido.fill = GridBagConstraints.BOTH;
        gbc_textFieldApellido.insets = new Insets(0, 0, 5, 0);
        gbc_textFieldApellido.gridx = 1;
        gbc_textFieldApellido.gridy = 3;
        getContentPane().add(textFieldApellido, gbc_textFieldApellido);
        textFieldNick.setColumns(10);
        
        //Correo
        
        lblIngreseCorreo= new JLabel("Correo:");
        lblIngreseCorreo.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblIngreseCorreo = new GridBagConstraints();
        gbc_lblIngreseCorreo.fill = GridBagConstraints.BOTH;
        gbc_lblIngreseCorreo.insets = new Insets(0, 0, 5, 5);
        gbc_lblIngreseCorreo.gridx = 0;
        gbc_lblIngreseCorreo.gridy = 4;
        getContentPane().add(lblIngreseCorreo, gbc_lblIngreseCorreo);
        
        
        textFieldCorreo = new JTextField();
        GridBagConstraints gbc_textFieldCorreo = new GridBagConstraints();
        gbc_textFieldCorreo.gridwidth = 2;
        gbc_textFieldCorreo.fill = GridBagConstraints.BOTH;
        gbc_textFieldCorreo.insets = new Insets(0, 0, 5, 0);
        gbc_textFieldCorreo.gridx = 1;
        gbc_textFieldCorreo.gridy = 4;
        getContentPane().add(textFieldCorreo, gbc_textFieldCorreo);
        textFieldCorreo.setColumns(10);
        
        //Fecha
        
        lblIngreseFecha = new JLabel("Fecha de Nacimiento: ");
        lblIngreseFecha.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblIngreseFecha = new GridBagConstraints();
        gbc_lblIngreseFecha.fill = GridBagConstraints.BOTH;
        gbc_lblIngreseFecha.insets = new Insets(0, 0, 5, 5);
        gbc_lblIngreseFecha.gridx = 0;
        gbc_lblIngreseFecha.gridy = 5;
        getContentPane().add(lblIngreseFecha, gbc_lblIngreseFecha);
        
        textFieldFecha = new JFormattedTextField(new SimpleDateFormat("dd/MM/yyyy"));
        GridBagConstraints gbc_textFieldFecha = new GridBagConstraints();
        gbc_textFieldFecha.gridwidth = 2;
        gbc_textFieldFecha.fill = GridBagConstraints.BOTH;
        gbc_textFieldFecha.insets = new Insets(0, 0, 5, 0);
        gbc_textFieldFecha.gridx = 1;
        gbc_textFieldFecha.gridy = 5;
        getContentPane().add(textFieldFecha , gbc_textFieldFecha);
        textFieldFecha.setColumns(10);
        
        
        //CI
        
        lblIngreseCi = new JLabel("C.I.:");
        lblIngreseCi.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblIngreseCi = new GridBagConstraints();
        gbc_lblIngreseCi.fill = GridBagConstraints.BOTH;
        gbc_lblIngreseCi.insets = new Insets(0, 0, 5, 5);
        gbc_lblIngreseCi.gridx = 0;
        gbc_lblIngreseCi.gridy = 6;
        getContentPane().add(lblIngreseCi, gbc_lblIngreseCi);
        
        textFieldCI = new JTextField();
        GridBagConstraints gbc_textFieldCI = new GridBagConstraints();
        gbc_textFieldCI.gridwidth = 2;
        gbc_textFieldCI.fill = GridBagConstraints.BOTH;
        gbc_textFieldCI.insets = new Insets(0, 0, 5, 0);
        gbc_textFieldCI.gridx = 1;
        gbc_textFieldCI.gridy = 6;
        getContentPane().add(textFieldCI, gbc_textFieldCI);
        textFieldCI.setColumns(10);
        
        //Antecedentes
        
        lblIngreseAntecedentes= new JLabel("Antecedentes:");
        lblIngreseAntecedentes.setHorizontalAlignment(SwingConstants.RIGHT);
        GridBagConstraints gbc_lblIngreseAntecedentes= new GridBagConstraints();
        gbc_lblIngreseAntecedentes.fill = GridBagConstraints.BOTH;
        gbc_lblIngreseAntecedentes.insets = new Insets(0, 0, 5, 5);
        gbc_lblIngreseAntecedentes.gridx = 0;
        gbc_lblIngreseAntecedentes.gridy = 7;
        getContentPane().add(lblIngreseAntecedentes, gbc_lblIngreseAntecedentes);
        
        textFieldAntecedentes= new JTextField();
        GridBagConstraints gbc_textFieldAntecedentes= new GridBagConstraints();
        gbc_textFieldAntecedentes.gridwidth = 2;
        gbc_textFieldAntecedentes.fill = GridBagConstraints.BOTH;
        gbc_textFieldAntecedentes.insets = new Insets(0, 0, 5, 0);
        gbc_textFieldAntecedentes.gridx = 1;
        gbc_textFieldAntecedentes.gridy = 7;
        getContentPane().add(textFieldAntecedentes, gbc_textFieldAntecedentes);
        textFieldAntecedentes.setColumns(10);
        
        
        btnAceptar = new JButton("Aceptar");
        GridBagConstraints gbc_btnAceptar = new GridBagConstraints();
        gbc_btnAceptar.fill = GridBagConstraints.BOTH;
        gbc_btnAceptar.insets = new Insets(0, 0, 0, 5);
        gbc_btnAceptar.gridx = 1;
        gbc_btnAceptar.gridy = 8;
        getContentPane().add(btnAceptar, gbc_btnAceptar);
       /* btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                cmdRegistroPacienteActionPerformed(arg0);
            }
        });*/
        
        
        
        btnCancelar = new JButton("Cancelar");
        GridBagConstraints gbc_btnCancelar = new GridBagConstraints();
        gbc_btnCancelar.fill = GridBagConstraints.BOTH;
        gbc_btnCancelar.gridx = 2;
        gbc_btnCancelar.gridy = 8;
        getContentPane().add(btnCancelar, gbc_btnCancelar);

        
    	}
}
