package es.deusto.ingenieria.proyecto.scape_room.domain;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Scanner;

import javax.swing.JDialog;
import javax.swing.JOptionPane;

import es.deusto.ingenieria.proyecto.scape_room.db.GestorBD;


public class Partida {
	static int GENERAR_ID = 0;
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
	Pendrive pendrive;
	
	//Información para el guardado de la partida
	private int idCriptico;
	private int idPartida;
	

	public Partida(String nombreJugador, boolean saltarIntro, Dificultad dificultad) {
		super();
		//Que al llamar a la BD devuelva el id de la partida y se le asigne al atributo después
		this.nombreJugador = nombreJugador;
		this.saltarIntro = saltarIntro;
		this.dificultad = dificultad;
		this.tiempoTotal = dificultad.getTiempo();
		this.tiempoJugado = 0;
		this.fechaInicio = LocalDateTime.now();
		this.completada = false;
		this.tipoFinal = TipoFinal.EN_CURSO;
		this.pendrive = new Pendrive();
		//llamar a crear la partida y que te devuelva el id
		//asignar el id
		this.idCriptico = this.idCripticoRandom();
		System.out.println("ID_CR = " + idCriptico);
		System.out.println("ID_PD = " + pendrive.getIdPendrive());
		this.idPartida = new GestorBD().crearPartida(tiempoTotal, dificultad, nombreJugador, 
				fechaInicio, saltarIntro, tipoFinal, idCriptico, pendrive.getIdPendrive());
				
		
	}
	
	
	
	public Partida(int tiempoTotal, Dificultad dificultad, int tiempoJugado, boolean completada, String nombreJugador,
			LocalDateTime fechaInicio, LocalDateTime fechaFin, boolean saltarIntro, TipoFinal tipoFinal,
			Pendrive pendrive, int idCriptico, int idPartida) {
		super();
		this.tiempoTotal = tiempoTotal;
		this.dificultad = dificultad;
		this.tiempoJugado = tiempoJugado;
		this.completada = completada;
		this.nombreJugador = nombreJugador;
		this.fechaInicio = fechaInicio;
		this.fechaFin = fechaFin;
		this.saltarIntro = saltarIntro;
		this.tipoFinal = tipoFinal;
		this.pendrive = pendrive;
		this.idCriptico = idCriptico;
		this.idPartida = idPartida;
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


	public Pendrive getPendrive() {
		return pendrive;
	}


	public void setPendrive(Pendrive pendrive) {
		this.pendrive = pendrive;
	}
	
	
	
	public void setSaltarIntro(boolean saltarIntro) {
		this.saltarIntro = saltarIntro;
	}



	public int getIdPartida() {
		return idPartida;
	}



	public void setIdPartida(int idPartida) {
		this.idPartida = idPartida;
	}
	
	
	

	public int getIdCriptico() {
		return idCriptico;
	}



	public void setIdCriptico(int idCriptico) {
		this.idCriptico = idCriptico;
	}



	private int idCripticoRandom() {
		int numCriptico = 1;
		try(BufferedReader reader = new BufferedReader(new FileReader("documents/cripticos.csv"))){
			while (reader.readLine()!=null) {
				numCriptico ++;
			}
		}catch(IOException e) {
			System.err.println("Error: no se a podido abrir el fichero de los crípticos");
		}
	
		int idCriptico = ((int) Math.random()*numCriptico+1);
		
		
		return idCriptico;
	}
	
}



