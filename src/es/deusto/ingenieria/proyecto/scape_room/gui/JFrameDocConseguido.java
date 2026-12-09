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

import es.deusto.ingenieria.proyecto.scape_room.domain.Partida;
import es.deusto.ingenieria.proyecto.scape_room.gui.components.BordeVentana;
import es.deusto.ingenieria.proyecto.scape_room.gui.components.JBotonLore;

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
				+ "en la carpeta 'Descargas'.</html>");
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
		
		botonContinuar = new JBotonLore("Abrir" + docConseguido);
		botonContinuar.setFocusPainted(false);
		
		panelEnhorabuena.add(panelCentral, BorderLayout.CENTER);
		panelEnhorabuena.add(botonContinuar, BorderLayout.SOUTH);
		
		this.add(panelEnhorabuena);
		
		this.setVisible(true);
	}
	
	public void eventosBoton() {		 
		
		botonContinuar.addActionListener(e -> {
			/* ACTION LISTENER CONTINUAR
			 * - Switch que abre el documento conseguido
			 * 
			 * - doc_expediente_jefe
			 * new JFrameModeloExpediente(Expediente.directorSis());
			 * 
			 * - armas (2)
			 * los abres
			 * 
			 * - doc_asesinatos
			 * new JTableAsesinatos();
			 */
			
			
			/*
			 * BASE DE DATOS
			 * -> actualizar Pendrive a conseguido
			 */
			
			
		});
	}
	
	
	
	public static void main(String[] args) {
		JFrameDocConseguido docConseguido = new JFrameDocConseguido("Doc_armas.doc");
	}

}
