package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.Point;
import java.awt.Toolkit;
import java.util.ArrayList;

import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import es.deusto.ingenieria.proyecto.scape_room.db.GestorBD;
import es.deusto.ingenieria.proyecto.scape_room.domain.Criptico;
import es.deusto.ingenieria.proyecto.scape_room.domain.Partida;

public class JDialogStickyNote extends JDialog {

	private static final long serialVersionUID = 1L;
	
	private JPanel pPrincipal;
	private JTextArea texto;
	private JPanel pCentral;

	public JDialogStickyNote(JFrameEscritorio frameEscritotio) {
		super(frameEscritotio,false);
		
		this.setLayout(new BorderLayout());
		this.setSize(275,250);
		this.setResizable(false);
		this.setUndecorated(true);
		
		pPrincipal = new JPanel(new BorderLayout());
		pPrincipal.setBackground(new Color(255, 238, 140));
		
		pCentral = new JPanel(new GridBagLayout());
		texto = new JTextArea();
		texto.setForeground(Color.BLACK);
		texto.setFont(new Font("Arial",Font.BOLD,24));
		texto.setOpaque(false);
		texto.setLineWrap(true);
        texto.setWrapStyleWord(true);
        texto.setPreferredSize(new Dimension(225,200));
        texto.setText("");
		pCentral.add(texto);
		pCentral.setBackground(new Color(255, 238, 140));
		
		pPrincipal.add(pCentral, BorderLayout.CENTER);
		this.add(pPrincipal, BorderLayout.CENTER);
	}

	public void setTexto(boolean texto, Partida partida) {
		
		Criptico criptico = new GestorBD().getCripticoById(partida.getIdCriptico());
		
		if ( texto ) {
			//El texto del criptico y el número de letras de la solución
			this.texto.setText(criptico.getFrase()+"\n("+criptico.getNumLetras()+")");
		} else {
			//Las pistas
			this.texto.setText("Definición: "+ criptico.getDefinicion() +"\n\n Indicador: "+ criptico.getIndicadores());
		}
		System.out.println(criptico.getFrase()+" ("+criptico.getNumLetras()+") + " + "Definición: "+ criptico.getDefinicion() +"\n\n Indicador:"+ criptico.getIndicadores());
	}
	
	public ArrayList<Integer> posicion() {
		ArrayList<Integer> coordenadas = new ArrayList<Integer>();
		
		// Dimensiones máximas de la pantalla:
		// IA:
		Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
		int ancho = pantalla.width;
		int alto = pantalla.height;
		//
		
		ArrayList<ArrayList<Integer>> resultado = new ArrayList<ArrayList<Integer>>();
		posiblesPosiciones(ancho - 300, alto - 320, resultado, new ArrayList<Integer>(), 4);
		//elegir una combinación al azar:
		coordenadas = resultado.get((int) (Math.random() * (resultado.size())));
		return coordenadas;
	}
	
	private void posiblesPosiciones(int maxAncho, int maxAlto, 
			ArrayList<ArrayList<Integer>> resultado, ArrayList<Integer> combinacion, int n){
		if (n==0) {
			//Comprobar si son validas:
		
			Point puntoA = new Point(combinacion.get(0), combinacion.get(1));
			Point puntoB = new Point(combinacion.get(2), combinacion.get(3));
			
			// Que sean puntos distintos:	
			if ((Math.abs(puntoA.x - puntoB.x) >= 275 || Math.abs(puntoA.y - puntoB.y) >= 270)) {
				resultado.add(new ArrayList<Integer>(combinacion));
			}
			
		}
		else {
			for (int i = 80; i <= maxAncho; i = i + 20) {
				// si es par comprobar que puede ser una altura :
				if (n % 2 != 0 && i <= maxAlto|| n % 2 == 0 &&  i >= 100) {
					combinacion.add(i);
					posiblesPosiciones(maxAncho, maxAlto, resultado, combinacion, n-1);
					combinacion.removeLast();
				}

			}
		}
		
		
		
		
	}
	/*public static void main(String[] args) {
		JDialogStickyNote nota = new JDialogStickyNote();
		nota.setTexto(true);
		nota.setVisible(true);
		JDialogStickyNote notaPista = new JDialogStickyNote();
		notaPista.setTexto(false);
		notaPista.setVisible(true);
	}*/

}
