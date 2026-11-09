package logica;

import java.io.Serializable;
import java.util.Objects;
import jakarta.persistence.Embeddable;

@Embeddable // Permite utilizar esta clase como clave primaria compuesta
public class ReservaArchivadaID implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long idPaciente;
    private Long idConsulta;

    protected ReservaArchivadaID() { //constuctor vacio req por JPA
    }

    public ReservaArchivadaID(Long idPaciente, Long idConsulta) { //la pk sera la COMB de ambos id
        this.idPaciente = idPaciente;
        this.idConsulta = idConsulta;
    }

    @Override
    public boolean equals(Object obj) { //funcion que Compara si dos claves compuestas son iguales
        if (this == obj) return true; //son el mismo
        if (!(obj instanceof ReservaArchivadaID)) return false; //si no es ni de este tipo ni gasto
        ReservaArchivadaID otro = (ReservaArchivadaID) obj;
        return Objects.equals(idPaciente, otro.idPaciente) //retorno tre solo si ambos coinciden
            && Objects.equals(idConsulta, otro.idConsulta);
    } 

    @Override
    public int hashCode() { // Genera un código hash utilizando ambos IDs
        return Objects.hash(idPaciente, idConsulta);
    }
}
