package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import es.deusto.ingenieria.proyecto.scape_room.domain.Dificultad;
import es.deusto.ingenieria.proyecto.scape_room.domain.Partida;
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
	
	public JFrameConfigCrearPartida(JFrameCrearCargarpartida ventanaPadre) {
		this.ventanaPadre = ventanaPadre;
		panelPrincipal = new JPanel(new BorderLayout());
		panelInfo = new JPanel(new GridLayout(3,2));
		panelBotones = new JPanel();
		
		JLabel labelNombre = new JLabel("Nombre del jugador: ");
		JLabel labelDificultad = new JLabel("Selecciona la dificultad: ");
		JLabel labelIntro = new JLabel("¿Quiéres omitir el tutorial y la introducción? ");
		
		nombreJugador = new JTextField();
		cbDificultad = new JComboBox<Dificultad>(Dificultad.values());
		intro = new JCheckBox("Saltar");
		
		panelInfo.add(labelNombre);
		panelInfo.add(nombreJugador);
		panelInfo.add(labelDificultad);
		panelInfo.add(cbDificultad);
		panelInfo.add(labelIntro);
		panelInfo.add(intro);
		
		JLabel titulo = new JLabel("NUEVA PARTIDA");
		
		bCancelar = new JBotonMenu("Cancelar");
		bCrear = new JBotonMenu("Crear");
		
		panelBotones.add(bCrear);
		panelBotones.add(bCancelar);
		
		panelPrincipal.add(titulo, BorderLayout.NORTH);
		panelPrincipal.add(panelInfo, BorderLayout.CENTER);
		panelPrincipal.add(panelBotones, BorderLayout.SOUTH);
		

		ponerEscchadoresBotones();
		this.setContentPane(panelPrincipal);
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
				}
				JFramePantallaInicio pantallaInicio = new JFramePantallaInicio(partida);
				ventanaPadre.dispose();
			}
			
		});
	}
	
	private Partida crearPartida() {
		Partida partida = new Partida(nombreJugador.getText(), intro.isSelected(),
				(Dificultad)cbDificultad.getSelectedItem());
		
		return partida;
	}

}
