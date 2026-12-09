
package datatypes;

import java.time.LocalDate;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

@XmlAccessorType(XmlAccessType.FIELD)
public class DTConsultaArchivada { 

    private String nombre;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate fechaConsulta;
    @XmlJavaTypeAdapter(LocalDateAdapter.class)
    private LocalDate fechaArchivo;
    private int numeroSala;
    private int cantidadNumeros;
    private float costo;
    private String nombreDiaConsulta;
    private String nicknameMedico;
    
    public DTConsultaArchivada() {}

    public DTConsultaArchivada(String nombre,LocalDate fechaConsulta,LocalDate fechaArchivo,
    		int numeroSala,int cantidadNumeros,float costo,String nombreDiaConsulta,String nicknameMedico) {
        this.nombre = nombre;
        this.fechaConsulta = fechaConsulta;
        this.fechaArchivo = fechaArchivo;
        this.numeroSala = numeroSala;
        this.cantidadNumeros = cantidadNumeros;
        this.costo = costo;
        this.nombreDiaConsulta = nombreDiaConsulta;
        this.nicknameMedico = nicknameMedico;
    }

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechaConsulta() {
        return fechaConsulta;
    }

    public LocalDate getFechaArchivo() {
        return fechaArchivo;
    }

    public int getNumeroSala() {
        return numeroSala;
    }

    public int getCantidadNumeros() {
        return cantidadNumeros;
    }

    public float getCosto() {
        return costo;
    }

    public String getNombreDiaConsulta() {
        return nombreDiaConsulta;
    }

    public String getNicknameMedico() {
        return nicknameMedico;
    }

    @Override
    public String toString() {
        return nombre;
    }

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setFechaConsulta(LocalDate fechaConsulta) {
		this.fechaConsulta = fechaConsulta;
	}

	public void setFechaArchivo(LocalDate fechaArchivo) {
		this.fechaArchivo = fechaArchivo;
	}

	public void setNumeroSala(int numeroSala) {
		this.numeroSala = numeroSala;
	}

	public void setCantidadNumeros(int cantidadNumeros) {
		this.cantidadNumeros = cantidadNumeros;
	}

	public void setCosto(float costo) {
		this.costo = costo;
	}

	public void setNombreDiaConsulta(String nombreDiaConsulta) {
		this.nombreDiaConsulta = nombreDiaConsulta;
	}

	public void setNicknameMedico(String nicknameMedico) {
		this.nicknameMedico = nicknameMedico;
	}
}

