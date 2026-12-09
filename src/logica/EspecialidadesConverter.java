package logica;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class EspecialidadesConverter
        implements AttributeConverter<List<String>, String> {

    @Override
    public String convertToDatabaseColumn(List<String> especialidades) { //convertimos a string
        if (especialidades == null) {
            return null;
        }
        return String.join(",", especialidades); //para unir varios strings en uno solo (la coma es lo q los separa)
    }

    @Override
    public List<String> convertToEntityAttribute(String datos) { //lo contrario a lo anterior, convertimos a especialidad
        if (datos == null || datos.isEmpty()) {
            return new ArrayList<>();
        }
        return new ArrayList<>(Arrays.asList(datos.split(",")));
    }
}
