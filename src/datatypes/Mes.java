package datatypes;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;

@XmlType(name = "Mes")
@XmlEnum
public enum Mes{
	Enero,
	Febrero, 
	Marzo, 
	Abril, 
	Mayo, 
	Junio, 
	Julio, 
	Agosto, 
	Septiembre, 
	Octubre, 
	Noviembre, 
	Diciembre
}
