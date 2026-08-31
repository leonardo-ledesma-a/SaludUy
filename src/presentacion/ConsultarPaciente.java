package presentacion;

import logica.IControladorUsuario;
import datatypes.DTConsulta;
import datatypes.DTPaciente;
import datatypes.DTReserva;

import java.awt.Component;
import javax.swing.JTextArea;
import java.awt.Color;
import javax.swing.JInternalFrame;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.JList;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.DefaultListModel;
import javax.swing.JScrollPane;
import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.format.DateTimeFormatter;

@SuppressWarnings("serial")
public class ConsultarPaciente extends JInternalFrame {
	private IControladorUsuario controladorU;
	private DetalleReserva ventanaReserva;
	
    private JTextField textFieldNombre;
    private JTextField textFieldApellido;
    private JTextField textFieldTipo;
    private JTextField textFieldCorreo;
    private JTextField textFieldFechaNacimiento;
    private JTextField textFieldFechaIngreso;
    private JTextField textFieldCI;
    private JTextArea textAreaAntecedentes;
    private JLabel lblCorreo;
    private JLabel lblCI;
    private JLabel lblFechaNacimiento;
    private JLabel lblFechaIngreso;
    private JLabel lblNombre;
    private JLabel lblApellido;
    private JLabel lblTipo;
    private JLabel lblReservas;
    private JList<DTReserva> listaReservas;
    private JLabel lblInfoUsuario;
    private JLabel lblAntecedentes;
    private JPanel panelContenido;
    private DefaultListModel<DTReserva> modeloLReservas; 
    
    
    public ConsultarPaciente(IControladorUsuario icu){
    	controladorU = icu;
    	
    	setResizable(false);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Consultar un Usuario");
        setBounds(30, 30, 500, 500); 
        
        
        panelContenido = new JPanel();
        panelContenido.setLayout(null);
        panelContenido.setPreferredSize(new java.awt.Dimension(420, 700)); 
        
       
        JScrollPane scrollPane = new JScrollPane(panelContenido);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(15);
        setContentPane(scrollPane);
    
        
        lblInfoUsuario = new JLabel("Información de Usuario");
        lblInfoUsuario.setBounds(185, 17, 180, 14);
        panelContenido.add(lblInfoUsuario);
        
        
        //NOMBRE
        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(10, 61, 65, 14);
        panelContenido.add(lblNombre);

        textFieldNombre = new JTextField();
        textFieldNombre.setEditable(false);
        textFieldNombre.setBounds(125, 54, 271, 30);
        panelContenido.add(textFieldNombre);
        
        
        //APELLIDO
        lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(10, 103, 65, 14);
        panelContenido.add(lblApellido);
        
        textFieldApellido = new JTextField();
        textFieldApellido.setEditable(false);
        textFieldApellido.setBounds(125, 96, 271, 30);
        panelContenido.add(textFieldApellido);
        
        
        //CORREO
        lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(10, 144, 65, 14);
        panelContenido.add(lblCorreo);
        
        textFieldCorreo = new JTextField();
        textFieldCorreo.setEditable(false);
        textFieldCorreo.setBounds(125, 137, 271, 30);
        panelContenido.add(textFieldCorreo);
        
        
        //TIPO
        lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(10, 186, 65, 14);
        panelContenido.add(lblTipo);
        
        textFieldTipo = new JTextField();
        textFieldTipo.setEditable(false);
        textFieldTipo.setBounds(125, 179, 271, 30);
        panelContenido.add(textFieldTipo);
        
        
        //FECHA NACIMIENTO
        lblFechaNacimiento = new JLabel("Fecha Nacimiento:");
        lblFechaNacimiento.setBounds(10, 228, 200, 14);
        panelContenido.add(lblFechaNacimiento);
        
        textFieldFechaNacimiento = new JTextField();
        textFieldFechaNacimiento.setEditable(false);
        textFieldFechaNacimiento.setBounds(125, 221, 271, 30);
        panelContenido.add(textFieldFechaNacimiento);
        
        
        //FECHA INGRESO
        lblFechaIngreso = new JLabel("Fecha Ingreso:");
        lblFechaIngreso.setBounds(10, 270, 100, 14);
        panelContenido.add(lblFechaIngreso);
        
        textFieldFechaIngreso = new JTextField();
        textFieldFechaIngreso.setEditable(false);
        textFieldFechaIngreso.setBounds(125, 263, 271, 30);
        panelContenido.add(textFieldFechaIngreso);
        
        
        //CI
        lblCI = new JLabel("CI:");
        lblCI.setBounds(10, 312, 100, 14);
        panelContenido.add(lblCI);
         
        textFieldCI = new JTextField();
        textFieldCI.setEditable(false);
        textFieldCI.setBounds(125, 305, 271, 30);
        panelContenido.add(textFieldCI);
        
        
        //RESERVAS
        lblReservas = new JLabel("Reservas:");
        lblReservas.setBounds(10, 354, 65, 14);
        panelContenido.add(lblReservas);
        
        listaReservas = new JList<DTReserva>();
        listaReservas.setCellRenderer(new DefaultListCellRenderer() {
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
        listaReservas.setBounds(125, 347, 271, 100);
        panelContenido.add(listaReservas);
        modeloLReservas = new DefaultListModel<>();
        listaReservas.setModel(modeloLReservas);
        
        JScrollPane scrollReservas = new JScrollPane(listaReservas);
        scrollReservas.setBounds(125, 347, 271, 100);
        panelContenido.add(scrollReservas);
        
        listaReservas.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    DTReserva reservaSeleccionada = listaReservas.getSelectedValue();
                    if (reservaSeleccionada != null) {
                        ventanaReserva.mostrarReserva(reservaSeleccionada);
                        ventanaReserva.setVisible(true);
                    }
                }
            }
        });
        
      //ANTECEDENTES
        lblAntecedentes = new JLabel("Antecedentes:");
        lblAntecedentes.setBounds(10, 459, 100, 14);
        panelContenido.add(lblAntecedentes);
        
        textAreaAntecedentes = new JTextArea();
        textAreaAntecedentes.setEditable(false);
        textAreaAntecedentes.setLineWrap(true);       
        textAreaAntecedentes.setWrapStyleWord(true);
        
        JScrollPane scrollAntecedentes = new JScrollPane(textAreaAntecedentes);
        scrollAntecedentes.setBounds(125, 459, 271, 80);
        panelContenido.add(scrollAntecedentes);
        panelContenido.add(textAreaAntecedentes);
         	
    }
    
    public void setVentanaReserva(DetalleReserva dtr) {
    	this.ventanaReserva = dtr;
    }
    
    public void llenarCampos(DTPaciente dtp) {
    	textFieldNombre.setText(dtp.getNombre());
    	textFieldApellido.setText(dtp.getApellido());
    	textFieldTipo.setText("Paciente");
    	textFieldCorreo.setText(dtp.getCorreo());
    	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    	textFieldFechaNacimiento.setText(dtp.getFechaNacimiento().format(formato));
    	textFieldFechaIngreso.setText(dtp.getFechaIngreso().format(formato));
    	textFieldCI.setText(dtp.getCi());
    	textAreaAntecedentes.setText(dtp.getAntecedentes());    	
    	modeloLReservas.clear();
    	if(dtp.getReservas() != null) {
    		modeloLReservas.addAll(dtp.getReservas());
    	}
    }
    
}