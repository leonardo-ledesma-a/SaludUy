package datatypes;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "EstadoConsulta")
@XmlEnum
public enum EstadoConsulta {
	Ingresada,
	Aceptada,
	Rechazada
}
