package config;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Properties;

import servicios.Publicador;
import servicios.PublicadorService;

public class ClienteWS {

    private static Publicador port = null;

    public static synchronized Publicador getPort() {
        if (port == null) {
            try {
                URL wsdl = new URL(cargarUrl() + "?wsdl");
                PublicadorService service = new PublicadorService(wsdl);
                port = service.getPublicadorPort();
            } catch (MalformedURLException e) {
                throw new RuntimeException("La URL del Servidor Central es inválida", e);
            }
        }
        return port;
    }

    private static String cargarUrl() {
        String ruta = System.getProperty("user.home")
                    + "/.saludUy/web.properties";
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