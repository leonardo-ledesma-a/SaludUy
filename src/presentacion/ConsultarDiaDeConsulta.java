package presentacion;

import logica.IControladorDiaConsulta;
import datatypes.DTDiaConsulta;
import datatypes.DTConsulta;
import datatypes.DTConsultaMedico;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;


public class ConsultarDiaDeConsulta extends JInternalFrame {
	private static final long serialVersionUID = 1L;
	private IControladorDiaConsulta controladorDC;
	private DetalleDiaConsulta ventanaDetalleDia;
	private DetalleConsulta ventanaDetalleCons;
	
	private JComboBox<DTDiaConsulta> comboDiasConsulta;
	private JLabel lblDiasConsulta;
	private JLabel lblConsultas;
	private JButton btnConsultarDia;
	private JButton btnConsultarConsulta;
	private JButton btnCerrar;
	private JComboBox<DTConsulta> comboConsultas;
	private JPanel panelContenido;
	
	
	public ConsultarDiaDeConsulta(IControladorDiaConsulta icd) {
		controladorDC = icd;
		
		setResizable(false);
		setIconifiable(true);
		setMaximizable(true);
		setDefaultCloseOperation(JInternalFrame.HIDE_ON_CLOSE);
		setClosable(true);
		setTitle("Consultar un Dia de Consulta");
		setBounds(30, 30, 450, 250);
		
		panelContenido = new JPanel();
		panelContenido.setLayout(null);
		getContentPane().add(panelContenido);
		
		
		//DIASCONSULTAS
		lblDiasConsulta = new JLabel("Dias de Consulta:");
		lblDiasConsulta.setBounds(20, 30, 110, 20);
		panelContenido.add(lblDiasConsulta);
		
		comboDiasConsulta = new JComboBox<DTDiaConsulta>();
		comboDiasConsulta.setBounds(140, 28, 250, 25);
		panelContenido.add(comboDiasConsulta);
		
		btnConsultarDia = new JButton("Consultar");
		btnConsultarDia.setBounds(20, 62, 110, 25);
		panelContenido.add(btnConsultarDia);
		
		
		//CONSULTAS
		lblConsultas = new JLabel("Consulta:");
		lblConsultas.setBounds(20, 110, 110, 20);
		panelContenido.add(lblConsultas);
		
		comboConsultas = new JComboBox<DTConsulta>();
		comboConsultas.setBounds(140, 108, 250, 25);
		comboConsultas.setEnabled(false);
		panelContenido.add(comboConsultas);
		
		btnConsultarConsulta = new JButton("Consultar");
		btnConsultarConsulta.setBounds(20, 145, 110, 25);
		btnConsultarConsulta.setEnabled(false);
		panelContenido.add(btnConsultarConsulta);
		
		btnCerrar = new JButton("Cerrar");
		btnCerrar.setBounds(280, 144, 110, 25);
		btnCerrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				setVisible(false);
			}
		});
		panelContenido.add(btnCerrar);
		
		
	    btnConsultarDia.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            DTDiaConsulta dia = (DTDiaConsulta) comboDiasConsulta.getSelectedItem();
	            //se fija si se selecciona algún día de consulta, y si no tira un mensaje
	            if (dia == null) {
	                JOptionPane.showMessageDialog(ConsultarDiaDeConsulta.this,
	                    "Debe seleccionar un día de consulta", "Error", JOptionPane.WARNING_MESSAGE);
	                return;
	            }
	            
	            ventanaDetalleDia.mostrarDia(dia);
	            ventanaDetalleDia.setVisible(true);
	            ventanaDetalleDia.toFront();
	            
	            comboConsultas.removeAllItems();
	            for (DTConsulta c : controladorDC.listarConsultasDiaConsulta(dia.getNombre())) {
	                comboConsultas.addItem(c);
	            }
	            comboConsultas.setSelectedIndex(-1);
	            comboConsultas.setEnabled(true);
	            btnConsultarConsulta.setEnabled(true);
	        }
	    });
	    
	    btnConsultarConsulta.addActionListener(new ActionListener() {
	        public void actionPerformed(ActionEvent e) {
	            DTConsulta c = (DTConsulta) comboConsultas.getSelectedItem();
	          //se fija si selecciona una consulta y sino tira un mensaje
	            if (c == null) {
	                JOptionPane.showMessageDialog(ConsultarDiaDeConsulta.this,
	                    "Debe seleccionar una consulta", "Error", JOptionPane.WARNING_MESSAGE);
	                return;
	            }
	            DTDiaConsulta dia = (DTDiaConsulta) comboDiasConsulta.getSelectedItem();
	            DTConsultaMedico detalle = controladorDC.seleccionarConsultaMedico(dia.getNombre(),c.getNombre());
	            ventanaDetalleCons.mostrarConsulta(detalle);
	            ventanaDetalleCons.setVisible(true);
	            ventanaDetalleCons.toFront();
	            
	        }
	    });
	}
	    
	
	public void setVentanaDetalleDia(DetalleDiaConsulta v) {
		this.ventanaDetalleDia = v;
	}
	
	public void setVentanaDetalleCons(DetalleConsulta v) {
		this.ventanaDetalleCons = v;
	}
	
	
	
	public void cargarDias() {
	    comboDiasConsulta.removeAllItems();
	    
	    //Para que los días de consulta se muestren en el orden de la semana
	    List<DTDiaConsulta> dias = new ArrayList<>(controladorDC.listarDiasConsultas());
	    dias.sort(Comparator.comparing(DTDiaConsulta::getDia));
	    
	    for (DTDiaConsulta dtdc : dias) {
	        comboDiasConsulta.addItem(dtdc);
	    }
	    comboDiasConsulta.setSelectedIndex(-1);
	    comboConsultas.removeAllItems();
	    comboConsultas.setEnabled(false);
	    btnConsultarConsulta.setEnabled(false);
	}

	
}