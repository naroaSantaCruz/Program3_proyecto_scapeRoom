package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class JFrameVisualizarImagenes extends JFrame{

	private static final long serialVersionUID = 1L;
	
	private ImageIcon imagen;
	private JLabel labelImagen;
	private int width;
	private int height;

	public JFrameVisualizarImagenes( String ruta, JPanel panel ) {
		this.setResizable(false);
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setLayout( new BorderLayout() );
		
		Dimension tamanoPantalla = Toolkit.getDefaultToolkit().getScreenSize();
        int anchoPantalla = tamanoPantalla.width;
        int altoPantalla = tamanoPantalla.height;
		
		File archivo = new File(ruta);
		if (!archivo.exists()) {
			JOptionPane.showMessageDialog(panel, "No se encuentra la imagen en: " + archivo.getAbsolutePath());
			return;
		}
		
		String[] partesRuta = ruta.split("/");
		String nombreFoto = partesRuta[partesRuta.length-1];
		
		try {
			// ImageIO valida que el contenido real sea una imagen soportada
			BufferedImage bufferedImage = ImageIO.read(archivo);
			
			if (bufferedImage == null) {
				JOptionPane.showMessageDialog(panel, "El archivo " + archivo.getName() + " está corrupto o tiene un formato no soportado (ej. WebP renombrado a PNG).");
				return;
			}
			
			width = bufferedImage.getWidth();
			height = bufferedImage.getHeight();
			imagen = new ImageIcon(bufferedImage);
			
			// Escalado proporcional si supera el tamaño máximo de pantalla
			if (width > anchoPantalla || height > altoPantalla) {
				double ratio = Math.min((double) anchoPantalla / width, (double) altoPantalla / height);
				width = (int) (width * ratio);
				height = (int) (height * ratio);
				
				Image escalada = imagen.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
				imagen = new ImageIcon(escalada);
			}
			
		} catch (IOException e) {
			JOptionPane.showMessageDialog(panel, "Error al leer la imagen: " + e.getMessage());
			return;
		}
		
		labelImagen = new JLabel();
		labelImagen.setIcon(imagen);
		this.add(labelImagen, BorderLayout.CENTER);
		
		this.setTitle(nombreFoto);
		this.setSize(new Dimension(width,height));
		this.setVisible(true);
	}
	
	public void cambiarTamanoPantalla( int width, int height ) {
		Image imagenEscalada = this.imagen.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
		this.imagen.setImage(imagenEscalada);
		this.setSize(new Dimension(width, height));
	}
	
	public static void main(String[] args) {
		JFrameVisualizarImagenes panelImagen = new JFrameVisualizarImagenes("images/pantalla_inicio/fondo_inicio_windows.jpg", null );
		panelImagen.cambiarTamanoPantalla(800, 800);
	}

}
