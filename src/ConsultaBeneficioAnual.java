
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;

import datatypes.DTBeneficioAnual;
import logica.IControladorUsuario;

public class ConsultaBeneficioAnual extends JInternalFrame {
	
	private String nickPaciente;
	private IControladorUsuario controlUsr; 
	private JList<DTBeneficioAnual> listaBA;
	private JLabel lblBA;
	private JButton btnEleccion;
	
	ConsultaBeneficioAnual(IControladorUsuario icu, String nickPaciente){
		controlUsr = icu;
		
		setResizable(false);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Beneficios Anuales ");
        setBounds(30, 30, 320, 280);
        
        getContentPane().setLayout(new BorderLayout(0,0));
        ((javax.swing.JComponent) getContentPane()).setBorder(
        	    javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10)
        	);
        
        listaBA = new JList<DTBeneficioAnual>();
        listaBA.setCellRenderer(new DefaultListCellRenderer() {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                
        	Component lineas = super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);   
            ((javax.swing.JComponent) lineas).setBorder(
                    BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, Color.LIGHT_GRAY), 
                    BorderFactory.createEmptyBorder(5, 8, 5, 8) 
                    )
                );
                return lineas;
            }
        });
        
        JScrollPane scrollPane = new JScrollPane(listaBA);
        getContentPane().add(scrollPane, BorderLayout.CENTER);
        lblBA = new JLabel("Beneficios Anuales de " + nickPaciente);
        lblBA.setHorizontalAlignment(SwingConstants.CENTER);
        getContentPane().add(lblBA, BorderLayout.NORTH);
        
        btnEleccion = new JButton("Seleccionar");
        JPanel panelBtn = new JPanel();
        panelBtn.setLayout(new FlowLayout(FlowLayout.CENTER));
        panelBtn.add(btnEleccion);
        getContentPane().add(panelBtn, BorderLayout.SOUTH);
        panelBtn.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 5, 0));
	}
		
		
		
	}
