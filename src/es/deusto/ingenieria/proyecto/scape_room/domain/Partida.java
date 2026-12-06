package es.deusto.ingenieria.proyecto.scape_room.domain;

import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Scanner;

import javax.swing.JDialog;
import javax.swing.JOptionPane;


public class Partida {
	//Información necesaria para la creación de la partida
	private int tiempoTotal;
	private Dificultad dificultad;
	private int tiempoJugado;
	private boolean completada;
	private String nombreJugador;
	private LocalDateTime fechaInicio;
	private LocalDateTime fechaFin;
	private boolean saltarIntro;
	private TipoFinal tipoFinal;
	
	//Información para el transcurso de la partida
	//TODO PONER EL PENDRIVE Y EL PUZZLE DEL ENCRIPTADO
	
	//Información para el guardado de la partida
	

	public Partida(String nombreJugador, boolean saltarIntro, Dificultad dificultad) {
		super();
		this.nombreJugador = nombreJugador;
		this.saltarIntro = saltarIntro;
		this.dificultad = dificultad;
		this.tiempoTotal = dificultad.getTiempo();
		this.tiempoJugado = 0;
		this.fechaInicio = LocalDateTime.now();
		this.completada = false;
		
		//llamar a funcion crear partida de la BD
		//llamas al constructor del pendrive (clase)
		//elegir criptico aleatorio de la BD (comentarle a Goiz que si hace una clase 'criptico' puede hacer una funcion 'elegir aleatorio')
		
	}
	
	public void reiniciar() {
		this.tiempoJugado = 0;
		this.completada = false;
	}
	
	
	public TipoFinal getTipoFinal() {
		return tipoFinal;
	}


	public void setTipoFinal(TipoFinal tipoFinal) {
		this.tipoFinal = tipoFinal;
	}


	public int getTiempoTotal() {
		return tiempoTotal;
	}

	public int getTiempoJugado() {
		return tiempoJugado;
	}

	public void setTiempoJugado(int tiempoJugado) {
		this.tiempoJugado = tiempoJugado;
	}

	public boolean isCompletada() {
		return completada;
	}

	public void setCompletada(boolean completada) {
		this.completada = completada;
	}

	public LocalDateTime getFechaFin() {
		return fechaFin;
	}

	public void setFechaFin(LocalDateTime fechaFin) {
		this.fechaFin = fechaFin;
	}

	public Dificultad getDificultad() {
		return dificultad;
	}

	public String getNombreJugador() {
		return nombreJugador;
	}
	
	public void setFechaInicio(LocalDateTime fechaInicio) {
	    this.fechaInicio = fechaInicio;
	}

	public LocalDateTime getFechaInicio() {
		return fechaInicio;
	}

	public boolean isSaltarIntro() {
		return saltarIntro;
	}

	
}



