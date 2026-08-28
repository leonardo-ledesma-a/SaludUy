package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Ventana (InternalFrame) para ver las consultas disponibles.
 * Extraída de Principal.java para aislar su responsabilidad.
 *
 * @author TProg2017
 */
public class VerConsultas extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    private JLabel lblConsultasDisponibles;
    private JComboBox comboBoxConsultas;
    private JButton btnCerrar;

    public VerConsultas() {

        setTitle("Ver consultas");
        setClosable(true);
        setBounds(815, 63, 517, 150);
        getContentPane().setLayout(null);

        lblConsultasDisponibles = new JLabel("Consultas disponibles");
        lblConsultasDisponibles.setBounds(157, 11, 137, 24);
        getContentPane().add(lblConsultasDisponibles);

        comboBoxConsultas = new JComboBox();
        comboBoxConsultas.setModel(new DefaultComboBoxModel(new String[] {"Consulta \"Nombre\": Fecha, número sala, números disponibles, costo"}));
        comboBoxConsultas.setBounds(10, 35, 481, 32);
        getContentPane().add(comboBoxConsultas);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(10, 78, 481, 31);
        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        getContentPane().add(btnCerrar);
    }

    public JComboBox getComboBoxConsultas() {
        return comboBoxConsultas;
    }
}