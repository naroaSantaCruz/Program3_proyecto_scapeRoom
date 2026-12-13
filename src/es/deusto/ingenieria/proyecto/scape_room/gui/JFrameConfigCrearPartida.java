package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import es.deusto.ingenieria.proyecto.scape_room.domain.Dificultad;
import es.deusto.ingenieria.proyecto.scape_room.domain.Partida;
import es.deusto.ingenieria.proyecto.scape_room.gui.components.BordePanelesMenu;
import es.deusto.ingenieria.proyecto.scape_room.gui.components.JBotonMenu;

public class JFrameConfigCrearPartida extends JFrame{

	private static final long serialVersionUID = 1L;
	
	private JPanel panelPrincipal;
	private JPanel panelInfo;
	private JPanel panelBotones;
	private JTextField nombreJugador;
	private JComboBox<Dificultad> cbDificultad;
	private JCheckBox intro;
	
	private JButton bCrear;
	private JButton bCancelar;
	
	private Partida partida;
	private JFrame ventanaPadre;
	private final Font FUENTE_TITULO = new Font("Bahnschrift",Font.BOLD,23);
	private final Font FUENTE_TEXTO = new Font("Bahnschrift",Font.BOLD,20);

	
	public JFrameConfigCrearPartida(JFrameCrearCargarpartida ventanaPadre) {
		this.ventanaPadre = ventanaPadre;
		panelPrincipal = new JPanel(new BorderLayout());
		panelInfo = new JPanel(new GridLayout(3,2,5,25));
		panelInfo.setOpaque(false);
		panelBotones = new JPanel();
		panelBotones.setOpaque(false);
		
		JLabel labelNombre = new JLabel("Nombre del jugador: ");
		labelNombre.setFont(FUENTE_TEXTO);
		JLabel labelDificultad = new JLabel("Selecciona la dificultad: ");
		labelDificultad.setFont(FUENTE_TEXTO);
		JLabel labelIntro = new JLabel("Omitir tutorial e introducción: ");
		labelIntro.setFont(FUENTE_TEXTO);
		
		nombreJugador = new JTextField();
		cbDificultad = new JComboBox<Dificultad>(Dificultad.values());
		intro = new JCheckBox(" Saltar");
		intro.setOpaque(false);
		intro.setFont(FUENTE_TEXTO);
		
		panelInfo.add(labelNombre);
		panelInfo.add(nombreJugador);
		panelInfo.add(labelDificultad);
		panelInfo.add(cbDificultad);
		panelInfo.add(labelIntro);
		panelInfo.add(intro);
		
		JLabel titulo = new JLabel("NUEVA PARTIDA");
		titulo.setHorizontalAlignment(JLabel.CENTER);
		titulo.setFont(FUENTE_TITULO);
		titulo.setBorder(BorderFactory.createEmptyBorder(10,10,30,10));
		
		bCancelar = new JBotonMenu("Cancelar");
		bCrear = new JBotonMenu("Crear");
		
		panelBotones.add(bCrear);
		panelBotones.add(bCancelar);
		panelBotones.setBorder(BorderFactory.createEmptyBorder(60,0,0,0));
		
		panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
		panelPrincipal.setOpaque(false);
		panelPrincipal.add(titulo, BorderLayout.NORTH);
		panelPrincipal.add(panelInfo, BorderLayout.CENTER);
		panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
		
		JLabel labelFondo = new JLabel();
		labelFondo.setIcon(new ImageIcon("images/cargar_partidas/fondoOpcionesCrear.png"));
		labelFondo.setLayout(new FlowLayout());
		labelFondo.add(panelPrincipal);
		
		ponerEscchadoresBotones();
		this.setUndecorated(true);
		this.setContentPane(labelFondo);
		this.setSize(new Dimension(700,400));
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.setVisible(true);
		
	}
	private void ponerEscchadoresBotones() {
		bCancelar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				JFrameConfigCrearPartida.this.dispose();
			}
			
		});
		bCrear.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				partida = crearPartida();
				//guardar la partida con una entreda en la tabla
				JFrameConfigCrearPartida.this.dispose();
				if (!partida.isSaltarIntro()) {
					JDialogHistoria dialog = new JDialogHistoria();
					JFramePantallaInicio pantallaInicio = new JFramePantallaInicio(partida);
				}
				else {
					JFrameEscritorio escritorio = new JFrameEscritorio(partida);
				}
				
				ventanaPadre.dispose();
			}
			
		});
	}
	
	private Partida crearPartida() {
		String nombre = nombreJugador.getText();
		if (nombre.equals("")) {
			nombre = "jugador_sin_nombre";
		}

		Partida partida = new Partida(nombre, intro.isSelected(),
				(Dificultad)cbDificultad.getSelectedItem());
		
		return partida;
	}

}
