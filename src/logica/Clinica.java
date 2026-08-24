package logica;

class Clinica {
private
	String nombre; 
	String descripcion;
	String direccion;
	String sitioWeb;
	float costoTicket;
	float costoConsulta;
public
	Clinica() {};
	Clinica(String nombre, String descripcion, 
			String direccion, String sitioWeb, float costoTicket, float costoConsulta){
		    this.nombre = nombre;
		    this.descripcion = descripcion;
		    this.direccion = direccion;
		    this.sitioWeb = sitioWeb;
		    this.costoTicket = costoTicket;
		    this.costoConsulta = costoConsulta;
		
	};
	Clinica(Clinica obj1){
		this.nombre = obj1.nombre; 
		this.descripcion = obj1.descripcion;
		this.direccion = obj1.direccion;
		this.sitioWeb = obj1.sitioWeb;
		this.costoTicket = obj1.costoTicket;
		this.costoConsulta = obj1.costoConsulta;
	};
	String getNombre() {
		return nombre;
	};
	String getDescripcion() {
		return descripcion;
	};
	String getDireccion() {
		return direccion;
	}; 
	String getsitioWeb() {
		return sitioWeb;
	};
	float getcostoTicket() {
		return costoTicket;
	};
	float getcostoConsulta() {
		return costoConsulta;
	};
	void setNombre(String nombre) {
		this.nombre = nombre;
	};
	void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	};
	void setDireccion(String direccion) {
		this.direccion = direccion;
	};
	void setcostoTicket(float costoTicket) {
		this.costoTicket = costoTicket;
	};
	void setcostoConsulta(float costoConsulta) {
		this.costoConsulta = costoConsulta;
	};    
}