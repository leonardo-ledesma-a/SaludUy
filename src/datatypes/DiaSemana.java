package datatypes;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "DiaSemana")
@XmlEnum
public enum DiaSemana {
	Lunes, Martes, Miercoles, Jueves, Viernes, Sabado, Domingo;
}
