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

    public SeleccionarDiaReserva() {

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
        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // TODO: lógica de confirmación de día seleccionado
            }
        });
        getContentPane().add(btnAceptar);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(338, 130, 96, 19);
        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        getContentPane().add(btnCerrar);
        
        JLabel lblNewLabel = new JLabel("ERROR: El día seleccionado no tiene consultas disponibles.");
        lblNewLabel.setBounds(10, 104, 442, 14);
        getContentPane().add(lblNewLabel);
        
       comboBoxDiaConsulta = new JComboBox();
       comboBoxDiaConsulta.setBounds(160, 18, 274, 22);
       getContentPane().add(comboBoxDiaConsulta);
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
}




