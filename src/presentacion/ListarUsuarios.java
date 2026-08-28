package presentacion;

import logica.IControladorUsuario;

import java.util.List;

import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.DefaultListModel;
import javax.swing.SwingConstants;
import javax.swing.JOptionPane;

import java.awt.BorderLayout;

@SuppressWarnings("serial")
public class ListarUsuarios extends JInternalFrame {
	private IControladorUsuario controladorU;
	
	private JList<String> listaU;
	private JLabel lblU;

	public ListarUsuarios(IControladorUsuario icu) {
		controladorU = icu;
		
		setResizable(true);
        setIconifiable(true);
        setMaximizable(true);
        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setClosable(true);
        setTitle("Listar Usuarios");
        setBounds(30, 30, 300, 200);
        
        getContentPane().setLayout(new BorderLayout(0,0));
        
        lblU = new JLabel("Usuarios Registrados");
        lblU.setHorizontalAlignment(SwingConstants.CENTER);
        getContentPane().add(lblU, BorderLayout.NORTH);
        
        listaU = new JList<String>();
        getContentPane().add(listaU, BorderLayout.CENTER);
            
	}
	
	 public void cargarUsuarios() {
         DefaultListModel<String> modeloLista = new DefaultListModel<String>();
         List<String> usuarios = controladorU.listarUsuarios();
         if (usuarios != null && !usuarios.isEmpty()) {
             modeloLista.addAll(usuarios);
         } else {
             JOptionPane.showMessageDialog(this, "No hay usuarios para listar.", "Aviso", JOptionPane.INFORMATION_MESSAGE);
         }
         listaU.setModel(modeloLista);
     }
	 
	 
	
}