package datatypes;

import java.time.LocalDate;
import jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class LocalDateAdapter extends XmlAdapter<String, LocalDate> {
	
	//Recibe String y lo pasa a LocalDate
    @Override
    public LocalDate unmarshal(String s) {
        return (s == null) ? null : LocalDate.parse(s);
    }
    
    //Recibe LocalDate y lo pasa a String
    @Override
    public String marshal(LocalDate t) {
        return (t == null) ? null : t.toString();
    }
}