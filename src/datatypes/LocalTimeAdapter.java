package datatypes;

import java.time.LocalTime;
import jakarta.xml.bind.annotation.adapters.XmlAdapter;

public class LocalTimeAdapter extends XmlAdapter<String, LocalTime> {
	
	//Recibe String y lo pasa a LocalTime
    @Override
    public LocalTime unmarshal(String s) {
        return (s == null) ? null : LocalTime.parse(s);
    }
    
    //Recibe LocalTime y lo pasa a String
    @Override
    public String marshal(LocalTime t) {
        return (t == null) ? null : t.toString();
    }
}