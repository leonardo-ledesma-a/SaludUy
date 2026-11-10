
package datatypes;

import java.time.LocalDate;

public class DTConsultaArchivada { 

    private final String nombre;
    private final LocalDate fechaConsulta;
    private final LocalDate fechaArchivo;
    private final int numeroSala;
    private final int cantidadNumeros;
    private final float costo;
    private final String nombreDiaConsulta;
    private final String nicknameMedico;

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
}

