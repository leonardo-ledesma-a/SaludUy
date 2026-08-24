package Logica;

public class Fabrica {
	private static Fabrica instance;
	private Fabrica(){
	};
	
	public Fabrica getInstance() {
		if (instance == null) {
			instance = new Fabrica();
		}
		return instance;
	};
	
	public IControladorUsuario getIControladorUsuario() {
		IControladorUsuario icu = new ControladorUsuario();
		return icu;
	}
	
	public IControladorDiaConsulta getIControladorDiaConsulta() {
		IControladorDiaConsulta icdc = new ControladorDiaConsulta();
		return icdc;
	}
}
