package presentacion;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

import utilidades.AlmacenImagenes;

public class Imagenes {

    public static ImageIcon cargar(AlmacenImagenes almacen, String nombreArchivo, String porDefecto, int ancho, int alto) {
        String nombre = (nombreArchivo == null || nombreArchivo.isBlank()) ? porDefecto : nombreArchivo;
        BufferedImage img = leer(almacen, nombre);
        if (img == null) {
            img = leer(almacen, porDefecto);
        }
        if (img == null) {
            return null;
        }
        return new ImageIcon(img.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH));
    }

    private static BufferedImage leer(AlmacenImagenes almacen, String nombre) {
        try {
            return ImageIO.read(new ByteArrayInputStream(almacen.getFile(nombre)));
        } catch (IOException e) {
            return null;
        }
    }
}