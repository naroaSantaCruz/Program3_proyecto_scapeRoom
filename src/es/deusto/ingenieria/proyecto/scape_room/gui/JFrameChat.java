package es.deusto.ingenieria.proyecto.scape_room.gui;


import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import es.deusto.ingenieria.proyecto.scape_room.domain.EstadoDocumento;
import es.deusto.ingenieria.proyecto.scape_room.domain.Partida;
import es.deusto.ingenieria.proyecto.scape_room.gui.components.JPanelMensaje;

public class JFrameChat extends JFrame{
	
	private static final long serialVersionUID = 1L;
	
	private Partida partida;
	
	private JButton archivoCifrado;
	private JPanel mensajeArchivo;
	private JLayeredPane burbuja;
	private JLabel burb;
	private JPanel botonText;
	private JLabel nombre;
	
	private JPanel chatApp; //panel principal
	private JPanel listaChats; //panel izquierda
	private JPanel infoChat; //linea north con la informacion sobre el chat
	private JPanel chat; //conversacion y boton escribir
	private JButton usu; //foto y nombre del usuario
	private JPanel pUsu;
	private JPanel escribir; //barra de escribir
	private JPanel panelConversacion;
	private JScrollPane scrollConversacion;
	
	private JLabel fotoPerfil;
	private JLabel fondoChat;
	private JLabel informacionChat;
	private JLabel nombreUsu;
	private JLabel emoji;
	private JLabel chatBloqueado;
	private JLabel textoPrev;
	private JLabel textoPost;
	private JLabel usuario;
	
	private String rutaFich = "documents/chat.csv";
	
	private ImageIcon imagenOriPerfil = new ImageIcon("images/chat_fjerda/fotoPerfilCuervo.png");
	private Image imagenRedimensionadaPerfil = imagenOriPerfil.getImage().getScaledInstance(45, 45, Image.SCALE_SMOOTH);
	private ImageIcon imagenPerfil = new ImageIcon(imagenRedimensionadaPerfil);
	
	private ImageIcon imagenOriEmoji = new ImageIcon("images/chat_fjerda/simboloEmojis.png");
	private Image imagenReEmoji = imagenOriEmoji.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
	private ImageIcon imagenEmoji = new ImageIcon(imagenReEmoji);
	
	private ImageIcon imagenDocOri = new ImageIcon("images/chat_fjerda/google-docs.png");
	private Image imagenReDoc = imagenDocOri.getImage().getScaledInstance(50, 66, Image.SCALE_SMOOTH);
	private ImageIcon imagenDoc = new ImageIcon(imagenReDoc);
	
	private ImageIcon imagenDocSelOri = new ImageIcon("images/chat_fjerda/google-docsSel.png");
	private Image imagenReDocSel = imagenDocSelOri.getImage().getScaledInstance(50, 66, Image.SCALE_SMOOTH);
	private ImageIcon imagenDocSel = new ImageIcon(imagenReDocSel);
	
	private ImageIcon imagenBOri = new ImageIcon("images/chat_fjerda/burbujaKorp.png");
	private Image imagenReB = imagenBOri.getImage().getScaledInstance(340, 90, Image.SCALE_SMOOTH);
	private ImageIcon imagenB = new ImageIcon(imagenReB);
	

	public JFrameChat(Partida partida) {
		this.partida = partida;
		this.setTitle("BlackBox Chat");
		this.setSize(1200, 800);
		this.setResizable(false);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		
		//panel principal
		chatApp = new JPanel(new BorderLayout());
		
		//panel lista de chats
		listaChats = new JPanel(new BorderLayout());
		listaChats.setBackground(new Color(128, 71, 43));
		listaChats.setPreferredSize(new Dimension(200,765));
		
		fotoPerfil = new JLabel();
		fotoPerfil.setIcon(imagenPerfil);
		fotoPerfil.setOpaque(false);
		
		nombreUsu = new JLabel("GhostKorp_Fj");
		nombreUsu.setForeground(Color.WHITE);
		nombreUsu.setFont(new Font("Romano", Font.ROMAN_BASELINE, 14));
		
		usu = new JButton();
		usu.setPreferredSize(new Dimension(200, 67));
		usu.setBackground(new Color(128, 71, 43));
		pUsu = new JPanel();
		pUsu.add(fotoPerfil, BorderLayout.WEST);
		pUsu.add(nombreUsu, BorderLayout.CENTER);
		pUsu.setOpaque(false);
		usu.add(pUsu);
		
		//action listeners del boton para visualizar la conversacion
		usu.addMouseListener(new java.awt.event.MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				// TODO Auto-generated method stub
				usu.setBackground(new Color(209, 116, 70));
			}
			@Override
			public void mouseReleased(MouseEvent e) {
				// TODO Auto-generated method stub
				usu.setBackground(new Color(128, 71, 43));
			}
			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub
				usu.setBackground(new Color(209, 116, 70));
			}
			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub
				usu.setBackground(new Color(128, 71, 43));
			}
			
		});
		
		usu.addActionListener(e -> {
			if(chat.isVisible()) {
				chat.setVisible(false);
				infoChat.setVisible(false);
			} else {
				chat.setVisible(true);
				infoChat.setVisible(true);
			}
			
		});
		listaChats.add(usu, BorderLayout.NORTH);
		
		
		//barra info del chat
		infoChat = new JPanel();
		infoChat.setBackground(new Color(240, 229, 209));
		infoChat.setPreferredSize(new Dimension(1200, 35));
		
		informacionChat = new JLabel("Última conexión: hace 2 días. | Contacto desconocido. | Número de mensajes: 76");
		informacionChat.setForeground(Color.DARK_GRAY);
		informacionChat.setFont(new Font("Arial", Font.HANGING_BASELINE, 16));
		
		infoChat.add(informacionChat);
		infoChat.setVisible(false);
		
		//panel del chat
		chat = new JPanel(new BorderLayout());
		
		fondoChat = new JLabel();
		fondoChat.setIcon(new ImageIcon("images/chat_fjerda/fondoChat2.jpeg"));
		fondoChat.setLayout(new BorderLayout());
		
		panelConversacion = new JPanel();
		panelConversacion.setLayout(new BoxLayout(panelConversacion, BoxLayout.Y_AXIS));
		panelConversacion.setOpaque(false);
		
		//añadir mensajes al JBox
		textoPrev = new JLabel("--------------------------- Mensajes previos no disponibles ---------------------------");
		textoPrev.setForeground(Color.WHITE);
		textoPrev.setFont(new Font("Monospaced", Font.BOLD, 15));
		textoPrev.setAlignmentX(CENTER_ALIGNMENT);
		textoPrev.setBorder(new EmptyBorder(50,0,50,0));
		panelConversacion.add(textoPrev);
		
		File converFich = new File(rutaFich);
		try {
			Scanner leerFich = new Scanner(converFich);
			while (leerFich.hasNextLine()) {
				String[] mensajeData = leerFich.nextLine().split(";");
				Integer usu = Integer.valueOf(mensajeData[0]);
				String[] textoMensaje = mensajeData[1].split("_");
				JPanelMensaje msg = new JPanelMensaje(usu, textoMensaje);
				panelConversacion.add(msg);
				panelConversacion.add(Box.createVerticalStrut(10));
			}
			leerFich.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//añadir mensaje con archivo con clave
		panelConversacion.add(añadirMensajeDoc());
		
		textoPost = new JLabel("--------------------------- chat bloqueado ---------------------------");
		textoPost.setForeground(Color.WHITE);
		textoPost.setFont(new Font("Monospaced", Font.BOLD, 15));
		textoPost.setAlignmentX(CENTER_ALIGNMENT);
		textoPost.setBorder(new EmptyBorder(50,0,50,0));
		panelConversacion.add(textoPost);
		
		//añadir JBox al scroll
		scrollConversacion = new JScrollPane(panelConversacion);
		scrollConversacion.setOpaque(false);
		scrollConversacion.getViewport().setOpaque(false);
		
		fondoChat.add(scrollConversacion, BorderLayout.CENTER);
		
		//barra escribir
		escribir = new JPanel(new BorderLayout());
		escribir.setBackground(new Color(222, 195, 224));
		escribir.setPreferredSize(new Dimension(1000, 45));
		escribir.setBorder(new EmptyBorder(10,0,10,60));
		
		emoji = new JLabel();
		emoji.setIcon(imagenEmoji);
		emoji.setBorder(new EmptyBorder(10,20,10,60));
		
		chatBloqueado = new JLabel("GhostKorp_Fj te ha bloqueado");
		chatBloqueado.setForeground(Color.BLACK);
		chatBloqueado.setFont(new Font("chat", Font.TRUETYPE_FONT, 13));
		chatBloqueado.setBackground(new Color(198, 158, 201));
		chatBloqueado.setOpaque(true);
		chatBloqueado.setPreferredSize(new Dimension(600, 20));
		chatBloqueado.setBorder(new LineBorder(Color.DARK_GRAY, 1));
		chatBloqueado.setHorizontalAlignment(SwingConstants.CENTER);
		chatBloqueado.setVerticalAlignment(SwingConstants.CENTER);
		
		escribir.add(emoji, BorderLayout.WEST);
		escribir.add(chatBloqueado, BorderLayout.CENTER);
		
		chat.add(escribir, BorderLayout.SOUTH);
		chat.add(fondoChat, BorderLayout.CENTER);
		chat.setVisible(false);
		
		//añadir elementos al panel principal
		chatApp.add(listaChats,BorderLayout.WEST);
		chatApp.add(infoChat, BorderLayout.NORTH);
		chatApp.add(chat, BorderLayout.CENTER);
		chatApp.setBackground(new Color(240, 229, 209));
		
		this.add(chatApp);
		
		this.setVisible(true);
	}
	
	public void contraseñaArchivo() {
		JPasswordField contrasena = new JPasswordField();
		contrasena.setPreferredSize(new Dimension(200,30));
		
		JLabel labelContra = new JLabel("Contraseña:");
		JPanel panelContra = new JPanel();
		panelContra.add(labelContra);
		panelContra.add(contrasena);
		panelContra.setPreferredSize(new Dimension(300,50));
		
		while ( true ) {
			contrasena.setText("");
			int respuesta = JOptionPane.showConfirmDialog(
                    chat, panelContra, "Acceso IMAGENES",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
			if(respuesta !=  JOptionPane.OK_OPTION) {
				return;
			}
        	String contraIntroducida = String.valueOf(contrasena.getPassword());
            if ( contraIntroducida.equals("MG9") ) {
            	//ayuda IA para borrar action listener
            	for(ActionListener al: archivoCifrado.getActionListeners()) {
            		archivoCifrado.removeActionListener(al);
            	}
            	archivoCifrado.addActionListener(e -> archivoDesbloqueado());
            	partida.getPendrive().actualizarEstado_armas_sis(EstadoDocumento.CONSEGUIDO);
            	new JFrameDocConseguido("DOC_ARMAS_SIS");
				return;
            } else {
            	JOptionPane.showMessageDialog(chat,"Contraseña incorrecta. Inténtalo de nuevo.","Error",JOptionPane.ERROR_MESSAGE);
            }
		}
	}
	
	public void archivoDesbloqueado() {
		new JFrameDocArmas();
		return;
	}
	
	public void abrirArchivo() {
		//dependiendo del estado del archivo en el pendrive se abre directamente o pide contraseña
		if (this.partida.getPendrive().getEstado_armas_sis().equals(EstadoDocumento.BLOQUEADO)) {
			contraseñaArchivo();
			return;
		} else {
			archivoDesbloqueado();
			return;
		}
	}
	
	public JPanel añadirMensajeDoc() {
		//panel rectangular para meter en el Box Layout
		mensajeArchivo = new JPanel(new BorderLayout());
		mensajeArchivo.setOpaque(false);
		
			//Usuario que sale debajo de la burbuja del mensaje
		usuario = new JLabel("GhostKorp_Fj");
		usuario.setOpaque(false);
		usuario.setFont(new Font("Monospaced", Font.BOLD, 13));
		usuario.setForeground(Color.LIGHT_GRAY);
			
			//Layered pane (ayuda por copilot) para poder poner la foto de la burbuja y la imagen superpuestas
		burbuja = new JLayeredPane();
		
			//Foto de la burbuja naranja del mensaje. Set bounds para dejar espacio en los margenes.
		burb = new JLabel(imagenB);
		burb.setBounds(40, 0, imagenB.getIconWidth(), imagenB.getIconHeight());
		
			//Boton con foto del doc
		archivoCifrado = new JButton();
		archivoCifrado.setBounds(60,15,50,66);
		archivoCifrado.setIcon(imagenDoc);
		archivoCifrado.setOpaque(false);
		archivoCifrado.setFocusPainted(false);
		archivoCifrado.setBorderPainted(false);
		archivoCifrado.setContentAreaFilled(false);
		archivoCifrado.setOpaque(false);
		
		archivoCifrado.addMouseListener(new MouseAdapter() {

			@Override
			public void mouseEntered(MouseEvent e) {
				archivoCifrado.setIcon(imagenDocSel);
			}

			@Override
			public void mouseExited(MouseEvent e) {
				archivoCifrado.setIcon(imagenDoc);
			}
		});
		
		archivoCifrado.addActionListener(e -> abrirArchivo());
		
			//Nombre del documento. Se coloca detras del boton.
		nombre = new JLabel("Registro_armas_SIS.doc");
		nombre.setForeground(Color.BLACK);
		nombre.setFont(new Font("Verdana", Font.BOLD, 14));
		nombre.setBorder(new EmptyBorder(0,10,0,0));
		
			//Panel con texto y boton
		botonText = new JPanel(new BorderLayout());
		botonText.add(archivoCifrado, BorderLayout.WEST);
		botonText.add(nombre, BorderLayout.CENTER);
		botonText.setOpaque(false);
		botonText.setBounds(60, 15, 360, 66);
		
			//la burbuja es el layered (por si acaso se me olvida)
		burbuja.setPreferredSize(
		    new Dimension(imagenB.getIconWidth(), imagenB.getIconHeight())
		);
		
			//se añade la foto de la burbuja primero (0) y encima (1) el panel con el doc y su nombre.
		burbuja.add(burb, Integer.valueOf(0));
		burbuja.add(botonText, Integer.valueOf(1));
		burbuja.setOpaque(false);
		burbuja.setBorder(new EmptyBorder(0,40,0,40));
		
		usuario.setHorizontalAlignment(SwingConstants.LEFT);
		usuario.setBorder(new EmptyBorder(0,40,2,0));
		
		
		mensajeArchivo.add(burbuja, BorderLayout.CENTER);
		mensajeArchivo.add(usuario, BorderLayout.SOUTH);
		
		return mensajeArchivo;
	}
	
//	public static void main(String[] args) {
//		JFrameChat chat = new JFrameChat();
//	}

}
