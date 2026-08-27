package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Ventana (InternalFrame) de confirmación de alta de reserva.
 * Extraída de Principal.java para aislar su responsabilidad.
 *
 * @author TProg2017
 */
public class AltaReserva extends JInternalFrame {

    private static final long serialVersionUID = 1L;

    private JLabel lblMensaje;
    private JButton btnCerrar;

    public AltaReserva() {

        setTitle("Alta reserva");
        setBounds(472, 40, 311, 135);
        getContentPane().setLayout(null);

        lblMensaje = new JLabel("LA RESERVA FUE DADA DE ALTA CON ÉXITO");
        lblMensaje.setBounds(21, 24, 249, 14);
        getContentPane().add(lblMensaje);

        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(21, 49, 254, 45);
        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        getContentPane().add(btnCerrar);
    }
}