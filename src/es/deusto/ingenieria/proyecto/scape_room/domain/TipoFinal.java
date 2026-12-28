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
	
	//funcion que devuelve una lista con las fotos(rutas o imageIcon) de las viñetas de cada caso
	public ArrayList<String> vinnetasFinal() {
		//lo he creado para que no de error, entiendo que esto ira con un switch como en getIcon()
		ArrayList<String> fotos = new ArrayList<String>();
		fotos.add("images/tipo_final/vin1.png");
		fotos.add("images/tipo_final/vin2.png");
		fotos.add("images/tipo_final/vin3.png");
		fotos.add("images/tipo_final/vin4.png");
		return fotos;
	}
	
	public ImageIcon getFondo() {
		return switch (this) {
		case SIS -> new ImageIcon("images/tipo_final/fondoFinalSis.png");
		case CARCEL -> new ImageIcon("images/tipo_final/fondoFinalCarcel.png");
		case MUERTE -> 	new ImageIcon("images/tipo_final/fondoFinalMuerte.png");
		case FUGA -> new ImageIcon("images/tipo_final/fondoFinalFuga.png");
		
		default -> new ImageIcon("images/tipo_final/fondoFinalVirus.png");					
	};	
	}
}
