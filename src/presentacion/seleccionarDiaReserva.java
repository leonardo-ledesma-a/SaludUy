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

    public SeleccionarDiaReserva() {

        setTitle("Seleccionar día reserva");
        setClosable(true);
        setMaximizable(true);
        setIconifiable(true);
        setBounds(10, 280, 493, 209);
        getContentPane().setLayout(null);

        JLabel lblIngreseDia = new JLabel("Ingrese día de consulta:");
        lblIngreseDia.setBounds(10, 39, 143, 14);
        getContentPane().add(lblIngreseDia);

        JSeparator separator = new JSeparator();
        separator.setBounds(167, 91, 1, 2);
        getContentPane().add(separator);

        JLabel notaDiaReserva = new JLabel("<html>NOTA: Luego de seleccionar el día de consulta, deberá seleccionar una consulta<br> entre las disponibles.</html>");
        notaDiaReserva.setBounds(10, 64, 457, 50);
        getContentPane().add(notaDiaReserva);

        btnAceptar = new JButton("Aceptar");
        btnAceptar.setBounds(258, 143, 102, 20);
        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // TODO: lógica de confirmación de día seleccionado
            }
        });
        getContentPane().add(btnAceptar);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(369, 144, 98, 19);
        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        getContentPane().add(btnCerrar);
        
        JComboBox comboBox = new JComboBox();
        comboBox.setBounds(155, 35, 312, 22);
        getContentPane().add(comboBox);
        
        JLabel lblNewLabel = new JLabel("ERROR: No hay consultas para el día seleccionado.");
        lblNewLabel.setBounds(10, 118, 427, 14);
        getContentPane().add(lblNewLabel);
    }

    /**
     * Inyecta la ventana de consultas disponibles, usada por el botón "Buscar".
     */
    public void setConsDCInternalFrame(JInternalFrame consDCInternalFrame) {
        this.consDCInternalFrame = consDCInternalFrame;
    }
    
}