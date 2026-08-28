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

    private JTextField textFieldDiaConsulta;
    private JList listaDiaConsulta;
    private JButton btnBuscar;
    private JButton btnAceptar;
    private JButton btnCerrar;

    public SeleccionarDiaReserva() {

        setTitle("Seleccionar día reserva");
        setClosable(true);
        setMaximizable(true);
        setIconifiable(true);
        setBounds(10, 280, 493, 246);
        getContentPane().setLayout(null);

        JLabel lblIngreseDia = new JLabel("Ingrese día de consulta:");
        lblIngreseDia.setBounds(10, 39, 143, 14);
        getContentPane().add(lblIngreseDia);

        textFieldDiaConsulta = new JTextField();
        textFieldDiaConsulta.setBounds(151, 36, 190, 20);
        textFieldDiaConsulta.setColumns(10);
        getContentPane().add(textFieldDiaConsulta);

        btnBuscar = new JButton("Buscar");
        btnBuscar.setBounds(351, 35, 84, 23);
        btnBuscar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (consDCInternalFrame != null) {
                    consDCInternalFrame.setVisible(true);
                }
            }
        });
        getContentPane().add(btnBuscar);

        listaDiaConsulta = new JList();
        listaDiaConsulta.setModel(new AbstractListModel() {
            String[] values = new String[] {"DiaConsulta1 ", "DiaConsulta2"};
            public int getSize() {
                return values.length;
            }
            public Object getElementAt(int index) {
                return values[index];
            }
        });
        listaDiaConsulta.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaDiaConsulta.setBounds(151, 54, 190, 39);
        getContentPane().add(listaDiaConsulta);

        JSeparator separator = new JSeparator();
        separator.setBounds(167, 91, 1, 2);
        getContentPane().add(separator);

        JLabel notaDiaReserva = new JLabel("<html>NOTA: Luego de seleccionar el día de consulta, deberá seleccionar una<br> consulta entre las disponibles.</html>");
        notaDiaReserva.setBounds(10, 124, 457, 50);
        getContentPane().add(notaDiaReserva);

        btnAceptar = new JButton("Aceptar");
        btnAceptar.setBounds(296, 185, 77, 20);
        btnAceptar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // TODO: lógica de confirmación de día seleccionado
            }
        });
        getContentPane().add(btnAceptar);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(390, 186, 77, 19);
        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        getContentPane().add(btnCerrar);
    }

    /**
     * Inyecta la ventana de consultas disponibles, usada por el botón "Buscar".
     */
    public void setConsDCInternalFrame(JInternalFrame consDCInternalFrame) {
        this.consDCInternalFrame = consDCInternalFrame;
    }

    public JTextField getTextFieldDiaConsulta() {
        return textFieldDiaConsulta;
    }

    public JList getListaDiaConsulta() {
        return listaDiaConsulta;
    }

}