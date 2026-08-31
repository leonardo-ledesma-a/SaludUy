package presentacion;

import logica.IControladorUsuario;
import datatypes.DTMedico;
import datatypes.DTConsulta;
import datatypes.DTReserva;

import javax.swing.DefaultListCellRenderer;
import java.awt.Component;
import java.awt.Color;
import javax.swing.JInternalFrame;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.JList;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JScrollPane;
import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

@SuppressWarnings("serial")
public class ConsultarMedico extends JInternalFrame {
	private IControladorUsuario controladorU;
	private DetalleConsulta ventanaConsulta;
	
    private JTextField textFieldNombre;
    private JTextField textFieldApellido;
    private JTextField textFieldTipo;
    private JTextField textFieldCorreo;
    private JTextField textFieldRegistro;
    private JTextField textFieldLicencia;
    private JTextField textFieldCosto;
    private JTextField textFieldWeb;
    private JLabel lblCorreo;
    private JLabel lblEspecialidad;
    private JLabel lblRegistro;
    private JLabel lblLicencia;
    private JLabel lblNombre;
    private JLabel lblApellido;
    private JLabel lblTipo;
    private JLabel lblConsulta;
    private JList<DTConsulta> listaConsultas;
    private DefaultListModel<DTConsulta> modeloLConsulta;
    private JLabel lblInfoUsuario;
    private JLabel lblCosto;
    private JLabel lblWeb;
    private JList<String> listaEspecialidad;
    private DefaultListModel<String> modeloLEspecialidad;
    private JPanel panelContenido;
    
    
    public ConsultarMedico(IControladorUsuario icu){
    	controladorU = icu;
    	
    	setResizable(false);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Consultar un Usuario");
        setBounds(30, 30, 450, 500); 
        
        
        panelContenido = new JPanel();
        panelContenido.setLayout(null);
        panelContenido.setPreferredSize(new java.awt.Dimension(420, 700)); 
        
       
        JScrollPane scrollPane = new JScrollPane(panelContenido);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.getVerticalScrollBar().setUnitIncrement(15);
        setContentPane(scrollPane);
    
        
        lblInfoUsuario = new JLabel("Información de Usuario");
        lblInfoUsuario.setBounds(165, 17, 180, 14);
        panelContenido.add(lblInfoUsuario);
        
        
        //NOMBRE
        lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(10, 61, 65, 14);
        panelContenido.add(lblNombre);

        textFieldNombre = new JTextField();
        textFieldNombre.setEditable(false);
        textFieldNombre.setBounds(110, 54, 271, 30);
        panelContenido.add(textFieldNombre);
        
        
        //APELLIDO
        lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(10, 103, 65, 14);
        panelContenido.add(lblApellido);
        
        textFieldApellido = new JTextField();
        textFieldApellido.setEditable(false);
        textFieldApellido.setBounds(110, 96, 271, 30);
        panelContenido.add(textFieldApellido);
        
        
        //CORREO
        lblCorreo = new JLabel("Correo:");
        lblCorreo.setBounds(10, 144, 65, 14);
        panelContenido.add(lblCorreo);
        
        textFieldCorreo = new JTextField();
        textFieldCorreo.setEditable(false);
        textFieldCorreo.setBounds(110, 137, 271, 30);
        panelContenido.add(textFieldCorreo);
        
        
        //TIPO
        lblTipo = new JLabel("Tipo:");
        lblTipo.setBounds(10, 186, 65, 14);
        panelContenido.add(lblTipo);
        
        textFieldTipo = new JTextField();
        textFieldTipo.setEditable(false);
        textFieldTipo.setBounds(110, 179, 271, 30);
        panelContenido.add(textFieldTipo);
        
        
        //REGISTRO
        lblRegistro = new JLabel("Registro:");
        lblRegistro.setBounds(10, 228, 65, 14);
        panelContenido.add(lblRegistro);
        
        textFieldRegistro = new JTextField();
        textFieldRegistro.setEditable(false);
        textFieldRegistro.setBounds(110, 221, 271, 30);
        panelContenido.add(textFieldRegistro);
        
        
        //LICENCIA
        lblLicencia = new JLabel("Licencia:");
        lblLicencia.setBounds(10, 270, 65, 14);
        panelContenido.add(lblLicencia);
        
        textFieldLicencia = new JTextField();
        textFieldLicencia.setEditable(false);
        textFieldLicencia.setBounds(110, 263, 271, 30);
        panelContenido.add(textFieldLicencia);
        
        
        //ESPECIALIDADES
        lblEspecialidad = new JLabel("Especialidades:");
        lblEspecialidad.setBounds(10, 312, 100, 14);
        panelContenido.add(lblEspecialidad);
         
        listaEspecialidad = new JList<String>();
        listaEspecialidad.setCellRenderer(new DefaultListCellRenderer() {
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
        modeloLEspecialidad = new DefaultListModel<String>();
        listaEspecialidad.setModel(modeloLEspecialidad);
        listaEspecialidad.setBounds(110, 305, 271, 30);
        panelContenido.add(listaEspecialidad);
        
        JScrollPane scrollEspecialidad = new JScrollPane(listaEspecialidad);
        scrollEspecialidad.setBounds(110, 305, 271, 100);
        panelContenido.add(scrollEspecialidad);
        
        
        //COSTO
        lblCosto = new JLabel("Costo:");
        lblCosto.setBounds(10, 424, 65, 14);
        panelContenido.add(lblCosto);
        
        textFieldCosto = new JTextField();
        textFieldCosto.setEditable(false);
        textFieldCosto.setBounds(110, 417, 271, 30);
        panelContenido.add(textFieldCosto);
        
        
        //WEB
        lblWeb = new JLabel("Web:");
        lblWeb.setBounds(10, 466, 65, 14);
        panelContenido.add(lblWeb);
        
        textFieldWeb = new JTextField();
        textFieldWeb.setEditable(false);
        textFieldWeb.setBounds(110,459, 271, 30);
        panelContenido.add(textFieldWeb);
        
        
        //CONSULTAS
        lblConsulta = new JLabel("Consultas:");
        lblConsulta.setBounds(10, 508, 65, 14);
        panelContenido.add(lblConsulta);
  
        listaConsultas = new JList<DTConsulta>();
        listaConsultas.setCellRenderer(new DefaultListCellRenderer() {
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
        modeloLConsulta = new DefaultListModel<>();
        listaConsultas.setModel(modeloLConsulta);
        listaConsultas.setBounds(110, 501, 271, 100);
        panelContenido.add(listaConsultas);
        
        JScrollPane scrollConsultas = new JScrollPane(listaConsultas);
        scrollConsultas.setBounds(110, 501, 271, 100);
        panelContenido.add(scrollConsultas);
        
       listaConsultas.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    DTConsulta consultaSeleccionada = listaConsultas.getSelectedValue();
                    if (consultaSeleccionada != null) {
                        ventanaConsulta.mostrarConsulta(consultaSeleccionada);
                        ventanaConsulta.setVisible(true);
                    }
                }
            }
        });
         	
    }
    
    public void setVentanaConsulta (DetalleConsulta dtc) {
    	this.ventanaConsulta = dtc;
	}	
    
    public void llenarCampos(DTMedico dtm) {
    	textFieldNombre.setText(dtm.getNombre());
    	textFieldApellido.setText(dtm.getApellido());
    	textFieldTipo.setText("Médico");
    	textFieldCorreo.setText(dtm.getCorreo());
    	textFieldRegistro.setText(dtm.getNroRegistro());
    	textFieldLicencia.setText(dtm.getLicencia().toString());
    	textFieldCosto.setText(String.format("%.1f", dtm.getCostoAdicional()));
    	textFieldWeb.setText(dtm.getSitioWeb());    	
    	modeloLEspecialidad.clear();
        if (dtm.getEspecialidades() != null) {
            modeloLEspecialidad.addAll(dtm.getEspecialidades());
        }
        modeloLConsulta.clear();
        if (dtm.getConsultas() != null) {
            modeloLConsulta.addAll(dtm.getConsultas());
        }    	
    }
	
}