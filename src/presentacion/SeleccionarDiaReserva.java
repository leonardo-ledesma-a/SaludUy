package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JList;
import javax.swing.ListSelectionModel;
import javax.swing.AbstractListModel;
import javax.swing.JSeparator;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import logica.IControladorDiaConsulta;
import datatypes.DTDiaConsulta;
import java.util.List;
import java.util.Iterator;
import excepciones.SinCuposDisponiblesException;
import datatypes.DTConsulta;
import logica.IControladorDiaConsulta;

/**
 * Ventana (InternalFrame) para seleccionar el día de una reserva de consulta.
 * Extraída de Principal.java para aislar su responsabilidad.
 *
 * @author TProg2017
 */
public class SeleccionarDiaReserva extends JInternalFrame {

    // Referencia a la ventana que se abre desde acá (botón "Buscar").
    // Se inyecta luego de construir el objeto, ver setter más abajo.
    private JInternalFrame consDCInternalFrame;
    private JButton btnAceptar;
    private JButton btnCerrar;
    private JComboBox comboBoxDiaConsulta;
    private IControladorDiaConsulta ICDC;

    public SeleccionarDiaReserva(IControladorDiaConsulta ICDC) {
    	this.ICDC = ICDC;
        setTitle("Seleccionar día reserva");
        setClosable(true);
        setMaximizable(true);
        setIconifiable(true);
        setBounds(10, 280, 459, 194);
        getContentPane().setLayout(null);

        JLabel lblIngreseDia = new JLabel("Ingrese día de consulta:");
        lblIngreseDia.setBounds(10, 22, 143, 14);
        getContentPane().add(lblIngreseDia);

        JSeparator separator = new JSeparator();
        separator.setBounds(167, 91, 1, 2);
        getContentPane().add(separator);

        JLabel notaDiaReserva = new JLabel("<html>NOTA: Luego de seleccionar el día de consulta, deberá seleccionar una consulta entre las disponibles.</html>");
        notaDiaReserva.setBounds(10, 47, 424, 55);
        getContentPane().add(notaDiaReserva);
        btnAceptar = new JButton("Aceptar");
        btnAceptar.setBounds(229, 129, 96, 20);

        getContentPane().add(btnAceptar);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(338, 130, 96, 19);

        getContentPane().add(btnCerrar);
        
        JLabel JLabelErrorDiaConsulta = new JLabel("ERROR: El día seleccionado no tiene consultas disponibles.");
        JLabelErrorDiaConsulta.setBounds(10, 104, 442, 14);
        getContentPane().add(JLabelErrorDiaConsulta);
        JLabelErrorDiaConsulta.setVisible(false);
       comboBoxDiaConsulta = new JComboBox();
       comboBoxDiaConsulta.setBounds(160, 18, 274, 22);
       getContentPane().add(comboBoxDiaConsulta);
       
       JLabel JLabelPorfavor = new JLabel("Por favor, seleccione un día de consulta.");
       JLabelPorfavor.setBounds(10, 104, 424, 14);
       getContentPane().add(JLabelPorfavor);
       JLabelPorfavor.setVisible(false);
      
       
       btnAceptar.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
              DTDiaConsulta seleccionado = (DTDiaConsulta) comboBoxDiaConsulta.getSelectedItem();
              if (seleccionado == null) {
               JLabelPorfavor.setVisible(true);
           	   JLabelErrorDiaConsulta.setVisible(false);
           	   
              }
              else if (NoTieneConsultas(seleccionado)) {
               JLabelPorfavor.setVisible(false);
           	   JLabelErrorDiaConsulta.setVisible(true);
              }
              else if (!NoTieneConsultas(seleccionado))
              {
            	  consDCInternalFrame.setVisible(true);
              }
              }
           }
       );
       
       btnCerrar.addActionListener(new ActionListener() {
           public void actionPerformed(ActionEvent e) {
        	   JLabelPorfavor.setVisible(false);
           	   JLabelErrorDiaConsulta.setVisible(false);
               setVisible(false);
           }
       });

    }

    /**
     * Inyecta la ventana de consultas disponibles, usada por el botón "Buscar".
     */
    public void setConsDCInternalFrame(AltaReserva consDCInternalFrame) {
        this.consDCInternalFrame = consDCInternalFrame;
    }
    
    public void agregarDias(List<DTDiaConsulta> DTDia) {
    	Iterator<DTDiaConsulta> it = DTDia.iterator();
    	DefaultComboBoxModel dias = new DefaultComboBoxModel();
    	while (it.hasNext()) {
    		DTDiaConsulta entry = it.next();
    		dias.addElement(entry);
    		
    	}
    	comboBoxDiaConsulta.setModel(dias);
    }    


    
public boolean NoTieneConsultas(DTDiaConsulta dt) {
    	return ICDC.listarConsultasDiaConsulta(dt.getNombre()).isEmpty();
    }
}




