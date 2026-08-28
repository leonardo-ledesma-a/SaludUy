package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JButton;

public class AltaDiaConsulta extends JInternalFrame  { //se comporta como una ventana q se puede abrir dentro de la ventana principal
	private static final long serialVersionUID = 1L; // identificador de version de la clase
	
	private JLabel lblMensaje;
	private JButton btnCerrar;
	
	public AltaDiaConsulta() {
		setTitle("Alta de Dia Consulta");
        setBounds(472, 40, 311, 135);
        getContentPane().setLayout(null);
        
        lblMensaje= new JLabel("El Dia Consulta fue registrado con exito");
        lblMensaje.setBounds(21, 24, 249, 14);
        getContentPane().add(lblMensaje);
        btnCerrar= new JButton("Cerrar");
        btnCerrar.setBounds(21, 49, 254, 45);
        btnCerrar.addActionListener(new ActionListener(){
        	public void actionPerformed(ActionEvent e) {
        		setVisible(false);
        		
        	}
        });
        getContentPane().add(btnCerrar);
		
	}
	

}
