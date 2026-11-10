package datatypes;

import java.time.LocalDate;

public class DTReservaArchivada {
    private final String nicknamePaciente;
    private final String nombreConsulta;
    private final boolean usaBeneficio;
    private final int numero;
    private final LocalDate fechaReserva;
    private final float costo;
    private final boolean asiste;
    private final String motivo;
    private final String diagnostico;
    public DTReservaArchivada(String nicknamePaciente,String nombreConsulta,boolean usaBeneficio,int numero,
            LocalDate fechaReserva,float costo,boolean asiste,String motivo,String diagnostico) {
        this.nicknamePaciente = nicknamePaciente;
        this.nombreConsulta = nombreConsulta;
        this.usaBeneficio = usaBeneficio;
        this.numero = numero;
        this.fechaReserva = fechaReserva;
        this.costo = costo;
        this.asiste = asiste;
        this.motivo = motivo;
        this.diagnostico = diagnostico;
    }
    
    public String getNicknamePaciente() {
        return nicknamePaciente;
    }

    public String getNombreConsulta() {
        return nombreConsulta;
    }

    public boolean isUsaBeneficio() {
        return usaBeneficio;
    }

    public int getNumero() {
        return numero;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }

    public float getCosto() {
        return costo;
    }

    public boolean isAsiste() {
        return asiste;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getDiagnostico() {
        return diagnostico;
    }
}
