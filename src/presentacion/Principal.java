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
        
        ConsultarUsuario consUsrInternalFrame = new ConsultarUsuario(ICU);
        frmSaludUy.getContentPane().add(consUsrInternalFrame);
        consUsrInternalFrame.setVisible(false);
        
        
        //Agregamos popup de "AltaReserva"
        AltaReserva popUpInternalFrame = new AltaReserva();
        frmSaludUy.getContentPane().add(popUpInternalFrame);
        popUpInternalFrame.setVisible(false);
        
        SeleccionarDiaReserva selecDiaInternalFrame = new SeleccionarDiaReserva();
        selecDiaInternalFrame.setLocation(50, 348);
        frmSaludUy.getContentPane().add(selecDiaInternalFrame);
        selecDiaInternalFrame.setVisible(false);
        
        VerConsultas consDCInternalFrame = new VerConsultas();
        consDCInternalFrame.setLocation(648, 300);
        frmSaludUy.getContentPane().add(consDCInternalFrame);
        consDCInternalFrame.setVisible(false);
        
        JMenuItem menuSalir = new JMenuItem("Salir");
        menuSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent arg0) {
                // Salgo de la aplicación
                frmSaludUy.setVisible(false);
                frmSaludUy.dispose();
            }
        });
        
        menuSistema.add(menuSalir);
        
        JMenu menuAlta = new JMenu("Alta");
        menuBar.add(menuAlta);
        
        JMenu menuConsultar = new JMenu("Consultar");
        menuBar.add(menuConsultar);
        
        JMenu menuConsultas = new JMenu("Reservar");
        menuBar.add(menuConsultas);
        
        JMenuItem btnReservadeConsulta = new JMenuItem("Reserva de consulta");
        btnReservadeConsulta.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		resConsInternalFrame.setVisible(true);
        	}
        });
        menuConsultas.add(btnReservadeConsulta);
        
    }
}







