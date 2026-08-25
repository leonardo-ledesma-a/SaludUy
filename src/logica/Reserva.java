package logica;
import datatypes.DTReserva;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Reserva {
private 
   		LocalDate fecha;
   		int nroPaciente;
		float Costo;
public 
 	  LocalDate getFecha() {
		return this.fecha;
};
 	  int getnroPaciente() {
 	  return this.nroPaciente;
 	  };
 	  
 	  float getCosto() {
 		  return this.Costo;
 	  }; 
 	  void setFecha(LocalDate Fecha) {
 		  this.fecha = Fecha;
 	  };
 	  void setnroPaciente(int nroPaciente) {
 		  this.nroPaciente = nroPaciente;
 	  };
 	  void setCosto(float Costo) {
 		  this.Costo = Costo;
 	  };
 	  Reserva(){};
 	  Reserva(LocalDate fecha, int nroPaciente, float Costo){
 		  this.fecha = fecha;
 		  this.nroPaciente = nroPaciente;
 		  this.Costo = Costo; 
 	  };
 	  Reserva(Reserva obj){
 		  this.fecha = obj.fecha;
 		  this.nroPaciente = obj.nroPaciente;
 		  this.Costo = obj.Costo; 
 	  };
 	  DTReserva getDTReserva() {
 		  DTReserva DT = new DTReserva(this.fecha, this.nroPaciente, this.Costo);
 		  return DT;
 	  };
 	  
};