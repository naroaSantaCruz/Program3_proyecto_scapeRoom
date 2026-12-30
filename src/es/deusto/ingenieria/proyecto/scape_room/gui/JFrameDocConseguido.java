package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import es.deusto.ingenieria.proyecto.scape_room.domain.EstadoDocumento;
import es.deusto.ingenieria.proyecto.scape_room.domain.Expediente;
import es.deusto.ingenieria.proyecto.scape_room.domain.Partida;
import es.deusto.ingenieria.proyecto.scape_room.gui.components.BordeVentana;
import es.deusto.ingenieria.proyecto.scape_room.gui.components.JBotonLore;
import es.deusto.ingenieria.proyecto.scape_room.gui.components.JFrameModeloExpediente;

public class JFrameDocConseguido extends JFrame{

	private static final long serialVersionUID = 1L;
	
	private Partida partida;
	
	private JPanel panelEnhorabuena;
	private JPanel panelCentral;
	private JPanel texto;
	private JButton botonContinuar;
	private JLabel titulo;
	private JLabel foto;
	private JLabel mensaje;
	
	private ImageIcon fotoDoc = new ImageIcon("images/menu_opciones_juego/simboloDoc.png");
	private Image fotoDocRedimensionada = fotoDoc.getImage().getScaledInstance(75, 100, Image.SCALE_SMOOTH);
	private ImageIcon fotoDocumento = new ImageIcon(fotoDocRedimensionada);
	
	
	public JFrameDocConseguido(String docConseguido) {
		setUndecorated(true);
		setTitle("¡ENHORABUENA!");
		setSize(360,200);
		setLocationRelativeTo(null);
		setBackground(new Color(0,0,0,0));
		setResizable(false);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		
		panelEnhorabuena = new JPanel(new BorderLayout());
		panelEnhorabuena.setOpaque(false);
		panelEnhorabuena.setBorder(new BordeVentana());
		
		panelCentral = new JPanel(new BorderLayout());
		panelCentral.setSize(360, 150);
		panelCentral.setOpaque(false);
		
		titulo = new JLabel("¡Enhorabuena!", SwingConstants.CENTER);
		titulo.setFont(new Font("Consolas", Font.BOLD, 20));
		titulo.setForeground(new Color(96,189,239));
		
		mensaje = new JLabel("<html>Has superado mi prueba y has conseguido el documento '"+ docConseguido +"'. Se te ha guardado "
				+ "en el explorador de archivos. </html>");
		mensaje.setFont(new Font("Consolas", Font.PLAIN, 14));
		mensaje.setForeground(Color.WHITE);
		
		texto = new JPanel(new BorderLayout());
		texto.add(titulo, BorderLayout.NORTH);
		texto.add(mensaje, BorderLayout.CENTER);
		texto.setOpaque(false);
		texto.setSize(300,150);
		
		foto = new JLabel();
		foto.setIcon(fotoDocumento);
		
		panelCentral.add(texto, BorderLayout.CENTER);
		panelCentral.add(foto, BorderLayout.EAST);
		
		botonContinuar = new JBotonLore("Abrir doc");
		botonContinuar.setFocusPainted(false);
		
		panelEnhorabuena.add(panelCentral, BorderLayout.CENTER);
		panelEnhorabuena.add(botonContinuar, BorderLayout.SOUTH);
		
		this.add(panelEnhorabuena);
		
		eventosBoton(docConseguido);
		
		this.setVisible(true);
	}
	
	public void eventosBoton(String docConseguido) {		 
		
		botonContinuar.addActionListener(e -> {
			//Switch que abre el documento conseguido y actualiza el pendrive
			dispose();
			switch (docConseguido) {
			case "DOC_EXPEDIENTE_JEFE":
				new JFrameModeloExpediente(Expediente.directorSis());
				break;
				//partida.getPendrive().actualizarEstado_expediente_jefe(EstadoDocumento.CONSEGUIDO);
			case "DOC_ARMAS_SIS":
				new JFrameDocArmas();
				break;
				//partida.getPendrive().actualizarEstado_armas_sis(EstadoDocumento.CONSEGUIDO);
			case "DOC_ARMAS_FJ":
				new JFrameDocArmasFj();
				break;
				//partida.getPendrive().actualizarEstado_armas_fj(EstadoDocumento.CONSEGUIDO);
			case "DOC_ASESINATOS":
				new JTableAsesinatos();
				break;
				//partida.getPendrive().actualizarEstado_asesinatos(EstadoDocumento.CONSEGUIDO);
			case "DOC_CORRUPTOS":
				new JTableCorruptos();
				break;
			//no estoy segura de si esto es necesario
			case "DOC_ARBOL_GENEALOGICO":
				new JFrameVisualizarImagenes("images/explorador_archivos/familia_fjerda.jpg", panelCentral);
				break;
				
			default:
				break;
			}
			
		});
	}
	
	
	
	public static void main(String[] args) {
		JFrameDocConseguido docConseguido = new JFrameDocConseguido("DOC_ARMAS_FJ");
	}

}
