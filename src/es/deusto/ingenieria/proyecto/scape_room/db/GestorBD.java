package es.deusto.ingenieria.proyecto.scape_room.db;

import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;


import es.deusto.ingenieria.proyecto.scape_room.domain.Dificultad;
import es.deusto.ingenieria.proyecto.scape_room.domain.Partida;
import es.deusto.ingenieria.proyecto.scape_room.domain.Pendrive;
import es.deusto.ingenieria.proyecto.scape_room.domain.TipoFinal;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GestorBD {
	
	protected static final String DATABASE_FILE = "resources/db/escapeRoom.db";
	protected static final String CONNECTION_STRING = "jdbc:sqlite:" + DATABASE_FILE;

	public void crearTablas() {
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
	
	public void insertarCripticos() {
		
	}
	

	public int crearPartida(int tiempoTotal, Dificultad dificultad, String nombreJugador,
	        LocalDateTime fechaInicio, boolean saltarIntro, TipoFinal tipoFinal,
	        int idCriptico, int idPendrive) {
		
		int idPartida = -1;
		
		try (Connection con = DriverManager.getConnection(CONNECTION_STRING)) {
			PreparedStatement pstmt = con.prepareStatement("PRAGMA foreign_keys = ON");
			pstmt.execute();
			pstmt.close();
			
			String sqlPartida="INSERT INTO PARTIDA (ID_PD, ID_CR, TIEMPO_TOTAL, DIFICULTAD, TIEMPO_JUGADO,COMPLETADA, "
					+ "NOMBRE_JUGADOR, FECHA_INICIO, SALTAR_INTRO, TIPO_FINAL) VALUES (?, ?, ?, ?, 0, 0, ?, ?, ?, ?)";
			
			pstmt=con.prepareStatement(sqlPartida);
			pstmt.setInt(1,idPendrive);
			pstmt.setInt(2, idCriptico);
			pstmt.setInt(3, tiempoTotal);
			pstmt.setString(4, dificultad.name());
			pstmt.setString(5,nombreJugador);
			pstmt.setString(6, fechaInicio.toString());
			pstmt.setBoolean(7, saltarIntro);
			pstmt.setString(8,tipoFinal.name());
			
			int filas=pstmt.executeUpdate();
			pstmt.close();
			
			//REVISAR ID PARTIDA
			if (filas==1) {
				pstmt = con.prepareStatement("SELECT last_insert_rowid()");//Se recupera el id que la BBDD le ha asignado a la partida
				ResultSet rs = pstmt.executeQuery();
				rs.next();
				idPartida= rs.getInt(1);
				rs.close();
				pstmt.close();
				System.out.format("\n - Partida creada con ID: %s",idPartida);
			} else {
				System.out.format("\n - No se ha creado la partida");
			}
			

		} catch (Exception ex) {
			System.err.format("\n* Error al crear la partida: %s", ex.getMessage());
			ex.printStackTrace();
		}

		return idPartida;
	}
	
	
	/*String sqlCriptico="SELECT ID_CR FROM CRIPTICO ORDER BY RANDOM() LIMIT 1"; //consulta SQL que le pide a la base de datos un críptico al azar
	pstmt=con.prepareStatement(sqlCriptico);
	ResultSet rs=pstmt.executeQuery();
	
	if(!rs.next()) {
		System.err.println("\n* No hay crípticos en la tabla CRIPTICO");
		rs.close();
		pstmt.close();
		return -1;
	}
	int idCr = rs.getInt("ID_CR"); //lee el valor de la columna ID_CR de la fila actual y lo guarda en idCr.
	rs.close();
	pstmt.close();
	
	*/

	
	public ArrayList<Partida> cargarPartida(boolean terminada) {
		String sentencia = "SELECT * FROM PARTIDA WHERE COMPLETADA == ?";
		ArrayList<Partida> partidas = new ArrayList<Partida>();
		
		try (Connection con = DriverManager.getConnection(CONNECTION_STRING);
				Statement stmt = con.createStatement()) {
				
				stmt.execute("PRAGMA foreign_keys = ON");
				
				try(PreparedStatement pstmt = con.prepareStatement(sentencia)){
					pstmt.setBoolean(1, terminada);
					
					ResultSet resultado = pstmt.executeQuery();
					while (resultado.next()) {
						int idPartida = resultado.getInt("ID_PART");
						int idCrip = resultado.getInt("ID_CR");
						int tiempo_total = resultado.getInt("TIEMPO_TOTAL");
						Dificultad dificultad = Dificultad.valueOf(resultado.getString("DIFICULTAD"));
						int tiempoJugado = resultado.getInt("TIEMPO_JUGADO");
						boolean completada = resultado.getBoolean("COMPLETADA");
						String nombre = resultado.getString("NOMBRE_JUGADOR");
						LocalDateTime fechaInicio = LocalDateTime.parse(resultado.getString("FECHA_INICIO"));
						LocalDateTime fechaFin = null;
						TipoFinal tipoFinal = TipoFinal.valueOf(resultado.getString("TIPO_FINAL"));
						if (terminada) {
							fechaFin = LocalDateTime.parse(resultado.getString("FECHA_FIN"));
						};
						boolean saltarIntro = resultado.getBoolean("SALTAR_INTRO");
						
						//Busacar y cargar el pendrive en base al id
						
						Partida partida = new Partida(tiempo_total, dificultad, tiempoJugado, completada, 
								nombre, fechaInicio, fechaFin, saltarIntro, tipoFinal, null, idCrip, idPartida);
						
						partidas.add(partida);
					};
				}
					
				catch(SQLException e) {
					System.err.format("[DB] Error al cargar las partidas: %s\n", e.getMessage());
				}
				
			} catch (SQLException e) {
				System.err.format("[DB] Error al crear tablas: %s\n", e.getMessage());
			}
		
		return partidas;
	}
	
	
	
	public void guardarPartida(Partida partida) {
		String sqlPartida = "UPDATE PARTIDA SET TIEMPO_JUGADO = ?, COMPLETADA = ?, FECHA_FIN = ?, TIPO_FINAL = ? "
                + "WHERE ID_PART = ?";

		String sqlPendrive = "UPDATE PENDRIVE SET DOC_ARMAS_SIS = ?, DOC_ARMAS_FJ = ?, DOC_ASESINATOS = ?, "
		                 + "DOC_CORRUPTOS = ?, DOC_EXPEDIENTE_JEFE = ? "
		                 + "WHERE ID_PD = (SELECT ID_PD FROM PARTIDA WHERE ID_PART = ?)";
		
		try (Connection con = DriverManager.getConnection(CONNECTION_STRING);
	        Statement stmt = con.createStatement()) {
	        stmt.execute("PRAGMA foreign_keys = ON");
	        
	        try(PreparedStatement pstmt=con.prepareStatement(sqlPartida)){
	        	pstmt.setInt(1, partida.getTiempoJugado());
	        	pstmt.setBoolean(2, partida.isCompletada());
	        	
	        	
	        	// FECHA_FIN puede ser null si la partida solo se ha pausado
	            if (partida.getFechaFin() != null) {
	                pstmt.setString(3, partida.getFechaFin().toString());
	            } else {
	                pstmt.setNull(3, java.sql.Types.VARCHAR);
	            }
	        
	            
	            if(partida.getTipoFinal()!=null) {
	            	pstmt.setString(4, partida.getTipoFinal().name());
	            }else {
	                pstmt.setString(4, "SIN_FINAL");
	            }
	            
	            //pstmt.setInt(5, partida.get); 
	            

	            int filas = pstmt.executeUpdate();
	            if (filas == 1) {
	                System.out.format("\n - Partida con ID %d guardada correctamente.\n");//partida.getIdPartida())
	            } else {
	                System.out.format("\n - No se encontró ninguna partida con ID %d para guardar.\n");//partida.getIdPartida())
	            }
	        
	        }

	        /*Pendrive pen=partida.getPendrive 
	        if (pen != null) {
	            try (PreparedStatement pstmtPd = con.prepareStatement(sqlPendrive)) {
	                pstmtPd.setString(1, pen.getEstado_armas_sis().name());
	                pstmtPd.setString(2, pen.getEstado_armas_fj().name());
	                pstmtPd.setString(3, pen.getEstado_asesinatos().name());
	                pstmtPd.setString(4, pen.getEstado_corruptos().name());
	                pstmtPd.setString(5, pen.getEstado_expediente_jefe().name());
	                pstmtPd.setInt(6, partida.getIdPartida());

	                pstmtPd.executeUpdate();
	            }
	        }
*/
	    } catch (SQLException e) {
	        System.err.format("[DB] Error al guardar la partida: %s\n", e.getMessage());
	        e.printStackTrace();
	    }
				
		
	};

}
