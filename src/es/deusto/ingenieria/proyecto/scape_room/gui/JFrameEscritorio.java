package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.AWTEvent;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.AWTEventListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

import es.deusto.ingenieria.proyecto.scape_room.db.GestorBD;
import es.deusto.ingenieria.proyecto.scape_room.domain.EstadoDocumento;
import es.deusto.ingenieria.proyecto.scape_room.domain.Partida;
import es.deusto.ingenieria.proyecto.scape_room.gui.components.JBotonInicio;
import es.deusto.ingenieria.proyecto.scape_room.gui.components.JPanelTimer;

public class JFrameEscritorio extends JFrame{

	private static final long serialVersionUID = 1L;
		// Paneles
		private JPanel panelPrincipal;
		private JLabel imagenFondo;
		private JPanel barraAbajo;
		private JPanel panelIzq;
		private JPanel panelCentro;
		private JPanel panelDerecha;
		private JPanel menuDesplegable;
		private JPanel panelAnag;
		private JPanelTimer panelTimer;
		
		// Componentes del escritorio
		private JLabel papelera;
		private JLabel explorador_archivos;
		private JLabel chat;

		// Componentes de la barra
		private JButton bInicio;
		private JTextField barraBusqueda;
		private JPanel panelPendrive;
		private JPanel pOpcionesPendrive;
		private JLabel lblPendrive;
		private JButton bPendrive;
		private JButton bPenDocs;
		private JButton bFlecha;
		private JLabel reloj;
		private Timer timer;
		private JFrameTerminal ventanaTerminal;
		private JButton terminal;
		
		private JFrameChat ventanaChat;
		private JButton bChat;
		
		private JFrameExploradorArchivos ventanaArchivos;
		private JButton bArchivos;


		// Botones del menú de inicio
		private JButton bApagar;
		private JButton bReiniciar;
		private JButton bSuspender;
		private JButton bCerrarSesion;
		

		
		private JDialogStickyNote nota;
		private JDialogStickyNote notaPista;
		
		private Partida partida;
		
		
		private AWTEventListener oyenteClics;  //para que al pulsar fuera se cierren los jpanels, IA
		
		
		//HACER Q LAS STICKY NOTES NO SALGAN POR ENCIMA DE LOS JFRAMES
		
	
	public JFrameEscritorio(Partida partida) {
		this.setUndecorated(true);
		this.partida = partida;
		crearFondo();
		crearBarraAbajo();
		crearMenuInicio();
		crearPanelPendrive();
		crearPanelAnag();
		crearPanelTimer();
		eventosBoton();
		cerrarPanelesAlPulsarFuera();
		generarNotes();
		configurarVentana();
		this.setVisible(true);
		if (partida.getTiempoJugado()==0){
			SwingUtilities.invokeLater(() -> {
				new JDialogVirus();         // se queda aquí hasta que el virus se cierra solo
				panelTimer.iniciarTimer();							// el tiempo empieza justo después
			});
		}
		else {
			panelTimer.iniciarTimer();
		}

	
	}
		
	
	//----------------------------------
	//FONDO Y ESCRITORIO
	//----------------------------------
		
	private void crearFondo() {
		panelPrincipal = new JPanel(new BorderLayout());
		imagenFondo = new JLabel();
		imagenFondo.setIcon(new ImageIcon("images/escritorio/fondo_windows.jpg"));
		imagenFondo.setLayout(null);
		
		//PAPELERA
		Image imPapelera = new ImageIcon("images/escritorio/papelera.png").getImage()
				.getScaledInstance(48, 48, Image.SCALE_SMOOTH);
		papelera = new JLabel("Papelera",new ImageIcon(imPapelera),SwingConstants.CENTER);
		papelera.setHorizontalTextPosition(SwingConstants.CENTER);
		papelera.setVerticalTextPosition(SwingConstants.BOTTOM);
		papelera.setForeground(Color.white);
		papelera.setBounds(20, 20, 90, 80);
		imagenFondo.add(papelera);
		
		Image imExplorador = new ImageIcon("images/escritorio/explorador_archivos.png").getImage()
				.getScaledInstance(48, 48, Image.SCALE_SMOOTH);
		explorador_archivos=new JLabel("Explorador", new ImageIcon(imExplorador), SwingConstants.CENTER);
		explorador_archivos.setHorizontalTextPosition(SwingConstants.CENTER);
		explorador_archivos.setVerticalTextPosition(SwingConstants.BOTTOM);
		explorador_archivos.setForeground(Color.WHITE);
		explorador_archivos.setBounds(20, 110, 90, 80); // 90 px más abajo que la papelera (que está en y=20)
		imagenFondo.add(explorador_archivos);
		
		
		Image imChat = new ImageIcon("images/escritorio/chat.png").getImage()
				.getScaledInstance(48, 48, Image.SCALE_SMOOTH);
		chat=new JLabel("Chat",new ImageIcon(imChat), SwingConstants.CENTER);
		chat.setHorizontalTextPosition(SwingConstants.CENTER);
		chat.setVerticalTextPosition(SwingConstants.BOTTOM);
		chat.setForeground(Color.WHITE);
		chat.setBounds(20, 200, 90, 80); // 90 px más abajo que el explorador de archivos (que está en y=110)
		imagenFondo.add(chat);

		
	}
	
	// -----------------------
	// BARRA ADMINISTRADOR TAREAS (inicio | apps | opciones)
	// -----------------------
	
	private void crearBarraAbajo() {
		
		barraAbajo = new JPanel(new BorderLayout());
		
		//-----Crear JPanel IZQUIERDA administrador de tareas-----
		panelIzq = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 5));
		panelIzq.setOpaque(false);
		
		Image imgLogo = new ImageIcon("images/escritorio/logo_windows.png").getImage()
						.getScaledInstance(24, 24, Image.SCALE_SMOOTH);
		bInicio = new JButton(new ImageIcon(imgLogo));
		bInicio.setFocusPainted(false);
		bInicio.setContentAreaFilled(false);
		bInicio.setBorderPainted(false);
		
		panelIzq.add(bInicio);
		
		
		//-----Crear JPanel CENTRO administrador de tareas-----
		panelCentro = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
		panelCentro.setOpaque(false);
		
		//Barra búsqueda
		barraBusqueda = new JTextField(" Buscar");
		barraBusqueda.setPreferredSize(new Dimension(300,30));
		barraBusqueda.setForeground(Color.gray);
		barraBusqueda.setBackground(Color.white);
		barraBusqueda.setEditable(true);
		panelCentro.add(barraBusqueda);
		
		
		
		//Terminal
		Image imTerminal=new ImageIcon("images/escritorio/terminal.png").getImage()
				.getScaledInstance(24, 24, Image.SCALE_SMOOTH);
		terminal = new JButton(new ImageIcon(imTerminal));
		terminal.setPreferredSize(new Dimension(40,35));
		terminal.setFocusPainted(false);
		terminal.setContentAreaFilled(false);
		terminal.setBorder(null);
		terminal.setToolTipText("Terminal");
		
		panelCentro.add(terminal);
		bChat = crearIconoBarra("images/escritorio/chat.png", "Chat");
		bArchivos = crearIconoBarra("images/escritorio/explorador_archivos.png", "Chat");
		
		
		
		//-----Crear JPanel DERECHA administrador tareas-----
		panelDerecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 5));
		panelDerecha.setOpaque(false);
		
		Image imFlecha = new ImageIcon("images/escritorio/flechaPendrive.png").getImage()
		        .getScaledInstance(20, 20, Image.SCALE_SMOOTH);
		bFlecha = new JButton(new ImageIcon(imFlecha));
		bFlecha.setFocusPainted(false);
		bFlecha.setContentAreaFilled(false);
		bFlecha.setBorderPainted(false);
		panelDerecha.add(bFlecha);
		
		String [] nombres= {"wifi","volumen","bateria"};
		for (String nombre : nombres) {
			Image img = new ImageIcon("images/escritorio/" + nombre + ".png").getImage()
					.getScaledInstance(20, 20, Image.SCALE_SMOOTH);
			JLabel icono = new JLabel(new ImageIcon(img));
			icono.setToolTipText(nombre); // texto al pasar el ratón
			panelDerecha.add(icono);
		}
		
		//Fecha y hora
		reloj = new JLabel();
		timer = new Timer(1000, e -> {
			LocalDateTime ahora = LocalDateTime.now();
			reloj.setText("<html><center>" + ahora.format(DateTimeFormatter.ofPattern("HH:mm"))
					+ "<br>" + ahora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + "</center></html>");
		});
		timer.setInitialDelay(0);
		timer.start();
		panelDerecha.add(reloj);
		
		//----Montar la barra----
		barraAbajo.add(panelIzq,BorderLayout.WEST);
		barraAbajo.add(panelCentro, BorderLayout.CENTER);
		barraAbajo.add(panelDerecha, BorderLayout.EAST);
		
	}
	
	// ----------------------------------------
	// MENÚ DE INICIO (apagar, reiniciar...)
	// ----------------------------------------
	
	private void crearMenuInicio() {
		
		menuDesplegable = new JPanel(new GridLayout(4,1,0,2));
		menuDesplegable.setBackground(new Color(240,240,240));
		menuDesplegable.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		menuDesplegable.setVisible(false);
		
		
		bApagar = new JBotonInicio("Apagar");
		bReiniciar = new JBotonInicio("Reiniciar");
		bSuspender = new JBotonInicio("Suspender");
		bCerrarSesion = new JBotonInicio("Cerrar sesión");
		
		
		menuDesplegable.add(bApagar);
		menuDesplegable.add(bReiniciar);
		menuDesplegable.add(bSuspender);
		menuDesplegable.add(bCerrarSesion);

		imagenFondo.add(menuDesplegable, 0);
		
	}
	
	
	private void crearPanelPendrive() {
	    panelPendrive = new JPanel(new BorderLayout());
	    panelPendrive.setBackground(new Color(240,240,240));
	    panelPendrive.setBorder(BorderFactory.createLineBorder(Color.GRAY));
	    panelPendrive.setVisible(false);

	    Image imPendrive = new ImageIcon("images/escritorio/pendrive.png").getImage()
	            .getScaledInstance(24, 24, Image.SCALE_SMOOTH);
	    lblPendrive = new JLabel(" Pendrive", new ImageIcon(imPendrive), SwingConstants.LEFT);
	    lblPendrive.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

	    pOpcionesPendrive=new JPanel(new GridLayout(2,1));
	    
	    bPendrive = new JBotonInicio("Extraer pendrive");
	    pOpcionesPendrive.setVisible(false); 
	    
	    //TODO añadir boton para que salga un JPanel para añadir los documentos
	    bPenDocs=new JBotonInicio("Añadir archivos");
	    

	    panelPendrive.add(lblPendrive, BorderLayout.NORTH);
	    pOpcionesPendrive.add(bPendrive);
	    pOpcionesPendrive.add(bPenDocs);
	    panelPendrive.add(pOpcionesPendrive, BorderLayout.CENTER);
	    

	    imagenFondo.add(panelPendrive, 0);
	}
	
	private void crearPanelAnag() {
		panelAnag=new JPanelAnagrama();
		imagenFondo.add(panelAnag,0);
	}
	
	private void crearPanelTimer() {
		partida.getNombreJugador();
		panelTimer = new JPanelTimer(partida);
		int anchoPantalla = Toolkit.getDefaultToolkit().getScreenSize().width; //IA
		panelTimer.setBounds(anchoPantalla - 180, 20, 160, 50);
		imagenFondo.add(panelTimer, 0);
		

	}
	
	
	// ----------------------------
	// EVENTOS
	// ----------------------------
	
	private void eventosBoton() {
		
		//PAPELERA
		
		papelera.addMouseListener(new MouseAdapter() {
		@Override
		public void mouseEntered(MouseEvent e) {
			// efecto de "seleccionado" al pasar por encima
			papelera.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 150)));
		
		}

		@Override
		public void mouseExited(MouseEvent e) {
			papelera.setBorder(null);
		}

		@Override
		public void mouseClicked(MouseEvent e) {
			if (e.getClickCount() == 2) { // doble clic, como en Windows
				new JFramePapelera();
				
			}
		}
	});
		
		//BARRA BUSQUEDA
		
		barraBusqueda.addMouseListener(new MouseAdapter() {
		@Override
		public void mouseEntered(MouseEvent e) {
			// al pasar por encima de la barra
			barraBusqueda.setBackground(new Color(230, 240, 255));
		}

		@Override
		public void mouseExited(MouseEvent e) {
			// al salir de la barra
			barraBusqueda.setBackground(Color.WHITE);
		}

		@Override
		public void mouseClicked(MouseEvent e) {
			// al pulsar. Hacer q al conseguir la contrase
			
			if(panelAnag.isVisible()) {
				barraBusqueda.setText("Buscar");
				panelAnag.setVisible(false);
			}else {
				panelAnag.setBounds(450,imagenFondo.getHeight() - 300, 400, 300);
				barraBusqueda.setText(" ");
				panelAnag.setVisible(true);
		}
			
			
		}
		
	});
		
		
		barraBusqueda.addActionListener(e->{
			String escrito=barraBusqueda.getText();
			if(partida.getPendrive().getEstado_corruptos().equals(EstadoDocumento.BLOQUEADO)) {
				if (((JPanelAnagrama) panelAnag).comprobar(escrito)) {
					new JFrameDocConseguido("DOC_CORRUPTOS");
					//partida.getPendrive().actualizarEstado_corruptos(EstadoDocumento.CONSEGUIDO);
					panelAnag.setVisible(false);
					barraBusqueda.setText("Buscar");
				}else {
					barraBusqueda.setText("Doc_corruptos"); //TODO poner el doc que es
				}
			}
		});
		
		
		//MENÚ DESPLEGABLE (botón logo)
		
		bInicio.addActionListener(e -> {
			if (menuDesplegable.isVisible()) {
				menuDesplegable.setVisible(false);
			} else {
				menuDesplegable.setBounds(10, imagenFondo.getHeight() - 150, 180, 140);
				menuDesplegable.setVisible(true);
		}
	});
			
		
		// FLECHA PENDRIVE
		
		bFlecha.addActionListener(e -> {
		    if (panelPendrive.isVisible()) {
		        panelPendrive.setVisible(false);
		        if(pOpcionesPendrive.isVisible()) {
		        	pOpcionesPendrive.setVisible(false);
		        }
		    } else {
		        panelPendrive.setBounds(imagenFondo.getWidth() - 220, imagenFondo.getHeight() - 90, 200, 80);
		        panelPendrive.setVisible(true);
		    }
		});

		// Al pulsar el pendrive, aparece "Extraer pendrive"
		lblPendrive.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		    	if(!pOpcionesPendrive.isVisible()) {
		        pOpcionesPendrive.setVisible(true);
		        panelPendrive.revalidate();
		        }else {
		        	pOpcionesPendrive.setVisible(false);
		        }
		        
		    }
		});

		// Al pulsar "Extraer pendrive": desaparece el pendrive
		bPendrive.addActionListener(e -> {
			int r=JOptionPane.showConfirmDialog(JFrameEscritorio.this,
					"¿Seguro que quieres extraerlo?","Extraer",JOptionPane.YES_NO_OPTION);
			if(r==JOptionPane.YES_OPTION) {
				JFrameEscritorio.this.dispose();
				cerrarApps();
			    new JFrameMenuPrincipal();
			}

 
		    panelPendrive.revalidate();
		    panelPendrive.repaint();

		});
		
		bPenDocs.addActionListener(e -> {
			System.out.println("Panel añadir docs");
			new JFrameAñadirDocumentosPen(partida.getPendrive());

		});
		
		//OPCIONES MENÚ INICIO
		
		bApagar.addActionListener(e -> {
			menuDesplegable.setVisible(false);
			int r = JOptionPane.showConfirmDialog(JFrameEscritorio.this,
					"¿Quieres rendirte? (No se guardará el progreso)", "Apagar", JOptionPane.YES_NO_OPTION);
			if (r == JOptionPane.YES_OPTION) {
				JFrameEscritorio.this.dispose();
				cerrarApps();
				panelTimer.terminarHilo();
				new JFrameMenuPrincipal();
		}
	});

		bReiniciar.addActionListener(e -> {
			menuDesplegable.setVisible(false);
			int r = JOptionPane.showConfirmDialog(JFrameEscritorio.this,
					"¿Quieres reiniciar la partida?", "Apagar", JOptionPane.YES_NO_OPTION);
			if (r == JOptionPane.YES_OPTION) {
				JFrameEscritorio.this.dispose();
				cerrarApps();
				new JFrameEscritorio(partida);
				panelTimer.terminarHilo();
		}
			
	});

		bSuspender.addActionListener(e -> {
			panelTimer.pausarReanudar();
			JOptionPane.showMessageDialog(null, "Juego pausado, pulse aceptar para reanudar");
			panelTimer.pausarReanudar();
	});

		bCerrarSesion.addActionListener(e -> {
			//Ir a la pantalla de inicio de sesion, guardando datos
			int r = JOptionPane.showConfirmDialog(JFrameEscritorio.this,
					"¿Quieres cerrar la sesión? (la partida se guardará)", "Cerrar", JOptionPane.YES_NO_OPTION);
			if (r == JOptionPane.YES_OPTION) {
				panelTimer.terminarHilo();
				new GestorBD().guardarPartida(partida);
				cerrarApps();
				JFrameEscritorio.this.dispose();
				new JFrameMenuPrincipal();		
		}

	});
		//mouse listener para que se cambie el borde
		terminal.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				terminal.setBorder(BorderFactory.createLineBorder(new Color(120, 160, 220)));
			}

			@Override
			public void mouseExited(MouseEvent e) {
				terminal.setBorder(null);
			}
		});
		
		//action listener para que vaya a el jframe
		terminal.addActionListener(e -> {
			ventanaTerminal=new JFrameTerminal(this.partida);
			
		});
		
		//EXPLORADOR ARCHIVOS
		explorador_archivos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				// efecto de "seleccionado" al pasar por encima
				explorador_archivos.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 150)));
			
			} 
			

			@Override
			public void mouseExited(MouseEvent e) {
				explorador_archivos.setBorder(null);
			}

			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) { 
					if (ventanaArchivos == null) { // solo la primera vez
						ventanaArchivos = new JFrameExploradorArchivos(partida);
						prepararVentana(ventanaArchivos, bArchivos);
					}
					mostarApp(ventanaArchivos, bArchivos);
				}
			}
		});
		
		
		//CHAT
		chat.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				// efecto de "seleccionado" al pasar por encima
				chat.setBorder(BorderFactory.createLineBorder(new Color(255, 255, 255, 150)));
			
			}

			@Override
			public void mouseExited(MouseEvent e) {
				chat.setBorder(null);
			}

			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) { 
					if (ventanaChat == null) { // solo la primera vez
						ventanaChat = new JFrameChat(partida);
						prepararVentana(ventanaChat, bChat);
					}
					mostarApp(ventanaChat, bChat);
				
				}
			}
		});
		
		//TIMER: (si se quiere pausar con el boton de esc)
		panelPrincipal.addKeyListener(new KeyAdapter() {

			@Override
			public void keyPressed(KeyEvent e) {
				if(e.getKeyCode() == KeyEvent.VK_ESCAPE) {
					panelTimer.pausarReanudar();
					JOptionPane.showMessageDialog(null, "Juego pausado, pulse aceptar para reanudar");
					panelTimer.pausarReanudar();
				}
			}
			
		});
		
		
}
	
	
	private JButton crearIconoBarra(String ruta, String nombre) {
		Image img=new ImageIcon(ruta).getImage().getScaledInstance(24, 24, Image.SCALE_SMOOTH);
		JButton boton = new JButton(new ImageIcon(img));
		boton.setToolTipText(nombre);
		boton.setPreferredSize(new Dimension(40, 35));
		boton.setFocusPainted(false);
		boton.setContentAreaFilled(false);
		boton.setBorder(null);
		boton.setVisible(false); // oculto hasta que se abra la app
		panelCentro.add(boton);
		return boton;
	}
	
	
	private void mostarApp(JFrame ventana, JButton icono) {
		ventana.setExtendedState(JFrame.NORMAL);
		ventana.setVisible(true);
		ventana.toFront();
		icono.setVisible(true);
	}
	
	
	
	//IA
	private void prepararVentana(JFrame ventana, JButton icono) {
		ventana.addWindowListener(new WindowAdapter() {
			@Override
			public void windowIconified(WindowEvent e) {
				ventana.setVisible(false);
			}
			@Override
			public void windowClosing(WindowEvent e) {  // al cerrar con la X
				icono.setVisible(false);                // el icono desaparece de la barra
			}
		});

		// al pulsar el iconito: se vuelve a mostrar
		icono.addActionListener(ev -> mostarApp(ventana, icono));
	}
	
	
	
	private void cerrarApps() {
		if (ventanaTerminal != null) {
			ventanaTerminal.dispose();
		}
		if (ventanaChat != null) {
			ventanaChat.dispose();
		}
		if (ventanaArchivos != null) {
			ventanaArchivos.dispose();
		}
		if(nota!=null) {
			nota.dispose();;
		}
		if(notaPista!=null) {
			notaPista.dispose();
		}
	}

	private void generarNotes() {
		nota = new JDialogStickyNote(this);
		ArrayList<Integer> posiciones = nota.posicion();
		nota.setTexto(true, partida);
		nota.setLocation(posiciones.get(0), posiciones.get(1));
		nota.setVisible(true);
		
		notaPista = new JDialogStickyNote(this);
		notaPista.setTexto(false, partida);
		notaPista.setLocation(posiciones.get(2), posiciones.get(3));
		notaPista.setVisible(true);
	}
	
	
	
	//Código extraído de una fuente externa (IA): ------------------
	//Fuente: Claude
	//Código adaptado a nuestro proyecto
	private void cerrarPanelesAlPulsarFuera() {
		oyenteClics = evento -> {
			if (evento.getID() != MouseEvent.MOUSE_PRESSED) {
				return;                                   // solo me interesan los clics
			}
			Component origen = ((MouseEvent) evento).getComponent();
			if (origen == null) {
				return;
			}

			cerrarSiFuera(menuDesplegable, bInicio, origen);
			cerrarSiFuera(panelPendrive, bFlecha, origen);
			cerrarSiFuera(panelAnag, barraBusqueda, origen);

			// al cerrarse, cada panel deja sus cosas como las dejaba su botón
			if (!panelPendrive.isVisible()) {
				pOpcionesPendrive.setVisible(false);
			}
			if (!panelAnag.isVisible()) {
				barraBusqueda.setText("Buscar");
			}
		};
		Toolkit.getDefaultToolkit().addAWTEventListener(oyenteClics, AWTEvent.MOUSE_EVENT_MASK);
	}

	// Cierra el panel si está abierto y el clic no ha sido ni dentro de él ni en su botón
	private void cerrarSiFuera(JPanel panel, Component botonQueLoAbre, Component origen) {
		if (panel.isVisible()
				&& !SwingUtilities.isDescendingFrom(origen, panel)
				&& !SwingUtilities.isDescendingFrom(origen, botonQueLoAbre)) {
			panel.setVisible(false);
		}
	}
	//---------------------------------------------------------------


	// --------------------------------
	// VENTANA
	// --------------------------------
	
	private void configurarVentana() {
		panelPrincipal.add(imagenFondo,BorderLayout.CENTER);
		panelPrincipal.add(barraAbajo,BorderLayout.SOUTH);
		panelPrincipal.setFocusable(true);
		this.add(panelPrincipal);
		
		
		
		this.addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosed(WindowEvent e) {
				Toolkit.getDefaultToolkit().removeAWTEventListener(oyenteClics);
			}
		});
		
		this.setTitle("Escritorio");
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setLocationRelativeTo(null);
		this.setResizable(false);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		
		
		
		
	}
	
}
