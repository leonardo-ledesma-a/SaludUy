package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Properties;

import jakarta.xml.ws.BindingProvider;
import servicios.Publicador;
import servicios.PublicadorService;

public class ClienteWS {

    private static Publicador port = null;

    public static synchronized Publicador getPort() {
        if (port == null) {
            try {
            	String url = cargarUrl();
            	
                URL wsdl = new URL(url + "?wsdl");
                PublicadorService service = new PublicadorService(wsdl);
                port = service.getPublicadorPort();
                
                BindingProvider bp = (BindingProvider) port;
                
                bp.getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, url);
                
                System.out.println("URL utilizada por Cliente Móvil: " + bp.getRequestContext().get(BindingProvider.ENDPOINT_ADDRESS_PROPERTY));
            } catch (MalformedURLException e) {
                throw new RuntimeException("La URL del Servidor Central es inválida", e);
            }
        }
        return port;
    }

    private static String cargarUrl() {
        String ruta = System.getProperty("user.home")
                    + "/.saludUy/movil.properties";
        Properties props = new Properties();
        try (InputStream in = new FileInputStream(ruta)) {
            props.load(in);
        } catch (IOException e) {
            throw new RuntimeException(
                "No se pudo leer el archivo de configuración: " + ruta, e);
        }
        String url = props.getProperty("servidor.url");
        if (url == null || url.isBlank()) {
            throw new RuntimeException(
                "Falta la propiedad 'servidor.url' en " + ruta);
        }
        return url.trim();
    }

}