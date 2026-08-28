package presentacion;


import java.awt.EventQueue;
import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JLabel;

import logica.Fabrica;
import logica.IControladorUsuario;
import logica.IControladorDiaConsulta;
import logica.IControladorClinica;


import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JMenu;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.GridBagLayout;
import java.awt.GridLayout;

import javax.swing.JComboBox;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JTextField;
import javax.swing.JButton;

public class Principal {

	private JFrame frmSaludUy;
	private RegistrarMedico regMedInternalFrame;
	private ConsultarUsuario consUsrInternalFrame;
	private IControladorUsuario ICU;
	private IControladorClinica ICC;
	private IControladorDiaConsulta ICDC;
	
	private AltaDiaConsulta altaDiaConsulta;
	
	
	//dimensiones
	private final int jframeX = 0;
    private final int jframeY = 0;
    private final int jframeW = 1300;
    private final int jframeH = 800;
    
    
    
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    Principal window = new Principal();
                    window.frmSaludUy.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
    
    
    public Principal() {
        Initialize();
    }
    
    private void Initialize() {
    	
    	frmSaludUy = new JFrame();
        frmSaludUy.setTitle("SaludUy");
        frmSaludUy.setBounds(jframeX, jframeY, jframeW, jframeH);
        frmSaludUy.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	Fabrica f = Fabrica.getInstance();
    	ICU = f.getIControladorUsuario();
    	ICDC = f.getIControladorDiaConsulta();
    	ICC = f.getIControladorClinica();
    	
    	
    	// Agregamos absolute layout
    	frmSaludUy.getContentPane().setLayout(null);
    	
    	//Agregamos internal frame de "Reserva consulta"
    	ReservaConsulta resConsInternalFrame = new ReservaConsulta(ICU);
    	frmSaludUy.getContentPane().add(resConsInternalFrame);
    	resConsInternalFrame.setVisible(false);
    	
        JMenuBar menuBar = new JMenuBar();
        frmSaludUy.setJMenuBar(menuBar);
        
        JMenu menuSistema = new JMenu("Sistema");
        menuBar.add(menuSistema);
        
        JMenu menuClinicas = new JMenu("Alta");
        menuBar.add(menuClinicas);
        
        JMenu menuUsuarios = new JMenu("Consultar");
        menuBar.add(menuUsuarios);
        
        JMenu menuConsultas = new JMenu("Reservar");
        menuBar.add(menuConsultas);


        ConsultarUsuario consUsrInternalFrame = new ConsultarUsuario(ICU);
        frmSaludUy.getContentPane().add(consUsrInternalFrame);


        consUsrInternalFrame.setVisible(false);
        
        
        //Agregamos popup de "AltaReserva"
        AltaReserva popUpInternalFrame = new AltaReserva();
        frmSaludUy.getContentPane().add(popUpInternalFrame);
        popUpInternalFrame.setVisible(false);
        
        SeleccionarDiaReserva selecDiaInternalFrame = new SeleccionarDiaReserva();
        selecDiaInternalFrame.setLocation(10, 284);
        frmSaludUy.getContentPane().add(selecDiaInternalFrame);
        selecDiaInternalFrame.setVisible(false);
        
        VerConsultas consDCInternalFrame = new VerConsultas();
        frmSaludUy.getContentPane().add(consDCInternalFrame);
        consDCInternalFrame.setVisible(false);
        
        //Ventana AltaDiaConsulta:
        altaDiaConsulta = new AltaDiaConsulta(ICDC);
        frmSaludUy.getContentPane().add(altaDiaConsulta);
        altaDiaConsulta.setVisible(false);
        JMenuItem menuAltaDiaConsulta = new JMenuItem("Alta Día Consulta");
        menuClinicas.add(menuAltaDiaConsulta);
        menuAltaDiaConsulta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                altaDiaConsulta.setVisible(true);
            }
        });
        
        //Ventana AltaClinica
        AltaClinica altaClinica= new AltaClinica(ICC);
        frmSaludUy.getContentPane().add(altaClinica);
        altaClinica.setVisible(false);
        JMenuItem menuAltaClinica= new JMenuItem("Alta Clinica");
        menuClinicas.add(menuAltaClinica);
        menuAltaClinica.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		altaClinica.setVisible(true);
        	}
        });
        
        JMenuItem menuSalir = new JMenuItem("Salir");
        menuSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                // Salgo de la aplicación
                frmSaludUy.setVisible(false);
                frmSaludUy.dispose();
            }
        });
        
        menuSistema.add(menuSalir);
        
        
        JMenuItem consUsuarioMenuItem = new JMenuItem("Consultar Usuario");
        consUsuarioMenuItem.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		consUsrInternalFrame.setVisible(true);
        	}
        });
        menuUsuarios.add(consUsuarioMenuItem);
        
        JMenuItem mntmNewMenuItem = new JMenuItem("Reserva de consulta");
        mntmNewMenuItem.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		resConsInternalFrame.setVisible(true);
        	}
        });
        menuConsultas.add(mntmNewMenuItem);
        
    }
}







