package presentacion;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import logica.IControladorUsuario;

/**
 * Ventana (InternalFrame) para la reserva de consultas.
 * Extraída de Principal.java para aislar su responsabilidad.
 *
 * @author TProg2017
 */
public class ReservaConsulta extends JInternalFrame {

    private IControladorUsuario ICU;

    // Referencias a otras ventanas que se abren desde acá.
    // Se inyectan luego de construir el objeto (ver setters más abajo),
    // porque en Principal se crean después que esta ventana.
    private JInternalFrame selecDiaInternalFrame;
    private JInternalFrame busPacInternalFrame;

    private JLabel lblSeleccioneDia;
    private JLabel lblSeleccionePaciente;
    private JButton btnCerrar;
    private JButton btnAltaReserva;
    private JButton btnSeleccionarDia;
    private JButton btnSeleccionarPaciente;

    public ReservaConsulta(IControladorUsuario icu) {
        this.ICU = icu;

        setTitle("Reserva consulta");
        setIconifiable(true);
        setMaximizable(true);
        setClosable(true);
        setBounds(10, 40, 416, 197);
        getContentPane().setLayout(null);

        lblSeleccioneDia = new JLabel("Seleccione día para consulta:");
        lblSeleccioneDia.setBounds(10, 28, 171, 14);
        getContentPane().add(lblSeleccioneDia);

        lblSeleccionePaciente = new JLabel("Seleccione paciente:");
        lblSeleccionePaciente.setBounds(10, 73, 252, 14);
        getContentPane().add(lblSeleccionePaciente);
        
        btnCerrar = new JButton("Cerrar");
        btnCerrar.setBounds(301, 126, 89, 23);
        btnCerrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });
        getContentPane().add(btnCerrar);

        btnAltaReserva = new JButton("Alta reserva");
        btnAltaReserva.setBounds(151, 126, 140, 23);
        btnAltaReserva.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // TODO: invocar caso de uso de alta de reserva vía ICU / controlador correspondiente
            }
        });
        getContentPane().add(btnAltaReserva);

        btnSeleccionarDia = new JButton("Seleccionar día");
        btnSeleccionarDia.setBounds(205, 24, 164, 23);
        btnSeleccionarDia.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (selecDiaInternalFrame != null) {
                    selecDiaInternalFrame.setVisible(true);
                }
            }
        });
        getContentPane().add(btnSeleccionarDia);

        btnSeleccionarPaciente = new JButton("Seleccionar paciente");
        btnSeleccionarPaciente.setBounds(205, 69, 164, 23);
        btnSeleccionarPaciente.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (busPacInternalFrame != null) {
                    busPacInternalFrame.setVisible(true);
                }
            }
        });
        getContentPane().add(btnSeleccionarPaciente);
    }

    /**
     * Inyecta la ventana de selección de día, usada por el botón "Seleccionar día".
     */
    public void setSelecDiaInternalFrame(JInternalFrame selecDiaInternalFrame) {
        this.selecDiaInternalFrame = selecDiaInternalFrame;
    }

    /**
     * Inyecta la ventana de búsqueda de paciente, usada por el botón "Seleccionar paciente".
     */
    public void setBusPacInternalFrame(JInternalFrame busPacInternalFrame) {
        this.busPacInternalFrame = busPacInternalFrame;
    }
}