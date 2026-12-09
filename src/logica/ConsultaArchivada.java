package logica;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import java.time.LocalDate;




@Entity //la clase es una entidad JPA
@Table(name= "CONSULTAS_ARCHIVADAS") //Nombramos la tabla en HSQLDB

public class ConsultaArchivada {
	
	@Id //clave primaria
	@GeneratedValue(strategy= GenerationType.IDENTITY) //el identificador se genera automatic
	private Long id;
	
	@Column(nullable=false, unique=true)
	private String nombre;
	
	@Column(nullable=false)
	private int numero_sala;
	
	@Column(nullable=false)
	private int cantidad_numeros;
	
	@Column(nullable=false)
	private LocalDate fecha_consulta;
	
	@Column(nullable=false)
	private float costo;
	
	@Column(nullable=false)
	private String nombre_Dia_consulta;
	
	@Column(nullable=false)
	private LocalDate fecha_archivo;
	
	//para la clave foranea:
	@ManyToOne
	@JoinColumn(name = "id_medico", nullable=false)
	private MedicoArchivado medico;
	
	protected ConsultaArchivada() { //req en JPA
	}
	public ConsultaArchivada(String nombre, int numeroSala,int cantidadNumeros, LocalDate fechaConsulta,
	        				float costo, String nombreDiaConsulta,MedicoArchivado medico) {
	    this.nombre = nombre;
	    this.numero_sala = numeroSala;
	    this.cantidad_numeros = cantidadNumeros;
	    this.fecha_consulta = fechaConsulta;
	    this.costo = costo;
	    this.nombre_Dia_consulta = nombreDiaConsulta;
	    this.fecha_archivo = LocalDate.now(); //fecha cuando archivamos la consulta
	    this.medico = medico;
	}

	public String getNombre() {
		return nombre;
	}

	public LocalDate getFechaConsulta() {
		return fecha_consulta;
	}

	public LocalDate getFechaArchivo() {
		return fecha_archivo;
	}

	public int getNumeroSala() {
		return numero_sala;
	}

	public int getCantidadNumeros() {
		return cantidad_numeros;
	}

	public float getCosto() {
		return costo;
	}

	public String getNombreDiaConsulta() {
		return nombre_Dia_consulta;
	}

	public MedicoArchivado getMedico() {
		return medico;
	}

}
