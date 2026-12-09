package utilidades;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.Properties;
import java.util.UUID;

import javax.imageio.ImageIO;

public class AlmacenImagenes {
	private final Path base;
	private static final long MAX_BYTES = 5L * 1024 * 1024;
	private static final List<String> EXTENSIONES = List.of(".jpg", ".jpeg", ".png");
	
	public AlmacenImagenes() {
		Properties props = cargarProps();
		String dir = props.getProperty("imagenes.dir", "~/saludUyImg");
		if (dir.startsWith("~")) {
			dir = System.getProperty("user.home") + dir.substring(1);
		}
		this.base = Path.of(dir).toAbsolutePath().normalize();
	}
	
	private Properties cargarProps() {
		String ruta = System.getProperty("user.home") + "/.saludUy/servidor.properties";
		Properties props = new Properties();
		try (InputStream in = new FileInputStream(ruta)) {
			props.load(in);
		} catch (IOException e) {
			throw new RuntimeException(
				"No se pudo leer el archivo de configuración: " + ruta, e);
		}
		return props;
	}
	
	
	private Path resolver(String name) throws IOException {
		if (name == null || name.isBlank()) {
			throw new IOException("Nombre de archivo inválido");
		}
		Path archivo = base.resolve(name).normalize();
		if (!archivo.startsWith(base)) {
			throw new IOException("Nombre de archivo inválido: " + name);
		}
		return archivo;
	}

		
	public byte[] getFile(String name) throws IOException {
		Path archivo = resolver(name);
		if (!Files.isRegularFile(archivo)) {
			throw new IOException("Imagen no encontrada: " + name);
		}
		return Files.readAllBytes(archivo);
	}

		
	private void guardarFile(String name, byte[] contenido) throws IOException {
		Path archivo = resolver(name);
		Files.createDirectories(archivo.getParent());
		Files.write(archivo, contenido, StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE);
	}
		
		
	public String guardarImagen(byte[] contenido, String nombreOriginal) throws IOException {
		if (contenido == null || contenido.length == 0) {
			throw new IllegalArgumentException("No se recibió ningún contenido");
		}
		if (contenido.length > MAX_BYTES) {
			throw new IllegalArgumentException("La imagen no puede superar los 5MB");
		}
		if (nombreOriginal == null || nombreOriginal.isBlank()) {
			throw new IllegalArgumentException("Nombre de archivo inválido");
		}

		int ultimoPunto = nombreOriginal.lastIndexOf(".");
		if (ultimoPunto <= 0 || ultimoPunto == nombreOriginal.length() - 1) {
			throw new IllegalArgumentException("El archivo no tiene una extensión válida");
		}

		String extension = nombreOriginal.substring(ultimoPunto).toLowerCase();
		if (!EXTENSIONES.contains(extension)) {
			throw new IllegalArgumentException("Formato de imagen no válido");
		}

		BufferedImage imagen;
		try {
			imagen = ImageIO.read(new ByteArrayInputStream(contenido));
		} catch (IOException e) {
			throw new IllegalArgumentException("El archivo no es una imagen válida.");
		}
		if (imagen == null) {
			throw new IllegalArgumentException("El archivo no es una imagen válida.");
		}

		String nombreArchivo = UUID.randomUUID() + extension;
		guardarFile(nombreArchivo, contenido);
		return nombreArchivo;
	}
}
