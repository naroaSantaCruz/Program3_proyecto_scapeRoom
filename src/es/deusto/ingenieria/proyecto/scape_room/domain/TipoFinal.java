package es.deusto.ingenieria.proyecto.scape_room.domain;

import java.awt.Color;
import java.util.ArrayList;

import javax.swing.ImageIcon;

//Codigo extraido de una fuente externa (no IA):
//Fuente: resoluciones de examenes del curso de ALUD (concretamente Parcial 2025)
//Código modificado para adaptarse a los valores requeridos

public enum TipoFinal {
	SIS,CARCEL,MUERTE,FUGA,VIRUS,EN_CURSO;

	
	public ImageIcon getIcon() {
		return switch (this) {
			case SIS -> new ImageIcon("images/menu_opciones_juego/finalSIS.png");
			case CARCEL -> new ImageIcon("images/menu_opciones_juego/finalCarcel.png");
			case MUERTE -> 	new ImageIcon("images/menu_opciones_juego/finalMuerte.png");
			case FUGA -> new ImageIcon("images/menu_opciones_juego/finalFuga.png");
			
			default -> new ImageIcon("images/menu_opciones_juego/finalVirus.png");					
		};				
	}
	
	public Color getColor() {
		return switch (this) {
			case SIS -> new Color(174,187,197);
			case CARCEL -> new Color(227,113,35);
			case MUERTE -> 	new Color(171,56,58);
			case FUGA -> new Color(63,97,185);
			
			default -> new Color(49,232,59);					
		};				
	}
	
	//funcion que devuelve una lista con las fotos(rutas o imageIcon) de las viñetas de cada caso
	public ArrayList<String> vinnetasFinal() {
		//lo he creado para que no de error, entiendo que esto ira con un switch como en getIcon()
		ArrayList<String> fotos = new ArrayList<String>();
		if (this.equals(SIS)) {
			fotos.add("images/tipo_final/finalSIS1.png");
			fotos.add("images/tipo_final/finalSIS2.png");
			fotos.add("images/tipo_final/finalSIS3.png");
			fotos.add("images/tipo_final/finalSIS4.png");
		}
		
		return fotos;
	}
	
	public ImageIcon getFondo() {
		return switch (this) {
		case SIS -> new ImageIcon("images/tipo_final/fondoFinalSis2.png");
		case CARCEL -> new ImageIcon("images/tipo_final/fondoFinalCarcel2.png");
		case MUERTE -> 	new ImageIcon("images/tipo_final/fondoFinalMuerte2.png");
		case FUGA -> new ImageIcon("images/tipo_final/fondoFinalFuga2.png");
		
		default -> new ImageIcon("images/tipo_final/fondoFinalVirus2.png");					
	};	
	}
}
