package es.deusto.ingenieria.proyecto.scape_room.db;

import java.sql.Statement;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GestorBD {
	
	protected static final String DATABASE_FILE = "resources/db/escapeRoom.db";
	protected static final String CONNECTION_STRING = "jdbc:sqlite:" + DATABASE_FILE;

	public void crearTablas() {
		// TODO Auto-generated constructor stub
		try {
			File dbFile = new File(DATABASE_FILE);
			
			File dir = dbFile.getParentFile();
			
			if (dir != null && !dir.exists()) {
				dir.mkdirs();
			}
		} catch (Exception e) {
			System.err.format("[DB] Error al preparar el archivo de BBDD: %s\n", e.getMessage());
		}
		
		String sqlTablaCrip = "CREATE TABLE IF NOT EXISTS CRIPTICO (\n"
				+ "ID_CR INTEGER PRIMARY KEY AUTOINCREMENT,\n" //codigo identificador criptico
				+ "FRASE TEXT NOT NULL,\n" //frase principal para resolver el criptico
				+ "SOLUCION TEXT NOT NULL,\n" //solucion del criptico
				+ "DEFINICION TEXT NOT NULL,\n" //parte de la frase referente a la def
				+ "INDICADOR TEXT,\n"//parte de la frase referente al indicador
				+ "RELLENO TEXT,\n" //parte de la frase referente al relleno
				+ "LETRAS INTEGER NOT NULL\n" //numero de letras de la palabra (solucion)
				+ ");";
		
		String sqlTablaPD = "CREATE TABLE IF NOT EXISTS PENDRIVE ("
				+ "ID_PD INTEGER PRIMARY KEY AUTOINCREMENT,\n"
				//por cada documento hay una columna en la que se guarda el estado (conseguido, bloqueado, guardado) correspondiente a un enum de pendrive
				+ "DOC_ARMAS_SIS TEXT NOT NULL,\n"
				+ "DOC_ARMAS_FJ TEXT NOT NULL,\n"
				+ "DOC_ASESINATOS TEXT NOT NULL,\n"
				+ "DOC_CORRUPTOS TEXT NOT NULL,\n"
				+ "DOC_EXPEDIENTE_JEFE TEXT NOT NULL\n"
				+ ");";
		
		String sqlTablaPartida = "CREATE TABLE IF NOT EXISTS PARTIDA ("
				+ "ID_PART INTEGER PRIMARY KEY AUTOINCREMENT,\n"
				+ "ID_PD INTEGER NOT NULL,\n" //identificador pendrive
				+ "ID_CR INTEGER NOT NULL,\n" //identificador criptico
				+ "TIEMPO_TOTAL INTEGER NOT NULL,\n"
				+ "DIFICULTAD TEXT NOT NULL,\n"
				+ "TIEMPO_JUGADO INTEGER NOT NULL,\n"
				+ "COMPLETADA BOOLEAN NOT NULL,\n"
				+ "NOMBRE_JUGADOR TEXT NOT NULL,\n"
				+ "FECHA_INICIO TEXT NOT NULL,\n"
				+ "FECHA_FIN TEXT,\n"
				+ "SALTAR_INTRO BOOLEAN NOT NULL,\n"
				+ "TIPO_FINAL TEXT NOT NULL,\n"				
				+ "FOREIGN KEY (ID_PD) REFERENCES PENDRIVE (ID_PD),\n"
				+ "FOREIGN KEY (ID_CR) REFERENCES CRIPTICO (ID_CR)\n"
				+ ");"; 
		
		try (Connection con = DriverManager.getConnection(CONNECTION_STRING);
			Statement stmt = con.createStatement()) {
			
			stmt.execute("PRAGMA foreign_keys = ON");
			
			stmt.executeUpdate(sqlTablaCrip);
			stmt.executeUpdate(sqlTablaPD);
			stmt.executeUpdate(sqlTablaPartida);
			
		} catch (SQLException e) {
			System.err.format("[DB] Error al crear tablas: %s\n", e.getMessage());
		}
		
	}

}
