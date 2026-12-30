package es.deusto.ingenieria.proyecto.scape_room.db;

import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import es.deusto.ingenieria.proyecto.scape_room.domain.Criptico;
import es.deusto.ingenieria.proyecto.scape_room.domain.Dificultad;
import es.deusto.ingenieria.proyecto.scape_room.domain.EstadoDocumento;
import es.deusto.ingenieria.proyecto.scape_room.domain.Partida;
import es.deusto.ingenieria.proyecto.scape_room.domain.Pendrive;
import es.deusto.ingenieria.proyecto.scape_room.domain.TipoFinal;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GestorBD {
	
	protected static final String DATABASE_FILE = "resources/db/escapeRoom.db3";
	protected static final String CONNECTION_STRING = "jdbc:sqlite:" + DATABASE_FILE;
	protected static final String CSV_CRIPTICOS = "documents/cripticos.csv";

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
	
	public void borrarDatosTablaCriptico() {
		String sqlDeleteC = "DELETE FROM CRIPTICO;";
		//Para que se eliminen los indices y empiecen otra vez en 1
		 String sqlReset = "DELETE FROM sqlite_sequence WHERE name='CRIPTICO';";
		
		try (Connection con = DriverManager.getConnection(CONNECTION_STRING);
			     PreparedStatement pStmt1 = con.prepareStatement(sqlDeleteC); 
				PreparedStatement pStmt2 = con.prepareStatement(sqlReset)){
			pStmt1.execute();
			pStmt2.execute();
		       System.out.println("Se han borrado los datos de la tabla CRIPTICO de forma correcta");
			} catch (Exception ex) {
				System.err.println(String.format("Error al borrar los datos: %s", ex.getMessage()));
			}
	}
	
	/**
	 * Recupera de la tabla CRIPTICO un criptico a partir de su solución. 
	 */
	public Criptico getCripticoBySolucion(String solucion) {
		Criptico c = null;
		String sql = "SELECT * FROM CRIPTICO WHERE solucion = ? LIMIT 1";
		
		try (Connection con = DriverManager.getConnection(CONNECTION_STRING);
		     PreparedStatement pStmt = con.prepareStatement(sql)) {			
			
			pStmt.setString(1, solucion);
			
			ResultSet rs = pStmt.executeQuery();			

			if (rs.next()) {
				c = new Criptico(rs.getInt("ID_CR"), 
						rs.getString("FRASE"), 
						rs.getString("SOLUCION"),
						rs.getString("DEFINICION"),
						rs.getString("INDICADOR"),
						rs.getString("RELLENO"),
						rs.getInt("LETRAS"));
			}
			
			rs.close();
			
			System.out.println((String.format("Se ha recuperado el criptico %s", c)));			
		} catch (Exception ex) {
			System.err.println((String.format("Error recuperar el criptico con solución %s: %s", solucion, ex.getMessage())));						
		}		
		
		return c;
	}
	
	/**
	 * Recupera de la tabla CRIPTICO un criptico a partir de su solución. 
	 */
	public Criptico getCripticoById(int id) {
		Criptico c = null;
		String sql = "SELECT * FROM CRIPTICO WHERE ID_CR = ? LIMIT 1";
		
		try (Connection con = DriverManager.getConnection(CONNECTION_STRING);
		     PreparedStatement pStmt = con.prepareStatement(sql)) {			
			
			pStmt.setInt(1, id);
			
			ResultSet rs = pStmt.executeQuery();			

			if (rs.next()) {
				c = new Criptico(rs.getInt("ID_CR"), 
						rs.getString("FRASE"), 
						rs.getString("SOLUCION"),
						rs.getString("DEFINICION"),
						rs.getString("INDICADOR"),
						rs.getString("RELLENO"),
						rs.getInt("LETRAS"));
			}
			
			rs.close();
			
			System.out.println((String.format("Se ha recuperado el criptico %s", c)));			
		} catch (Exception ex) {
			System.err.println((String.format("Error recuperar el criptico con id %d: %s", id, ex.getMessage())));						
		}		
		
		return c;
	}
	
	public void insertarCripticos(Criptico... cripticos) {
		String sql = "INSERT INTO CRIPTICO (frase, solucion, definicion, indicador, relleno, letras) VALUES (?, ?, ?, ?, ?, ?);";
		
		try (Connection con = DriverManager.getConnection(CONNECTION_STRING);
				 PreparedStatement pStmt = con.prepareStatement(sql)) {
			
				for ( Criptico c: cripticos ) {
					pStmt.setString(1, c.getFrase());
					pStmt.setString(2, c.getSolucion());
					pStmt.setString(3, c.getDefinicion());
					pStmt.setString(4, c.getIndicadores());
					pStmt.setString(5, c.getRellenos());
					pStmt.setInt(6, c.getNumLetras());
					
					if (pStmt.executeUpdate() != 1) {
						System.err.println(String.format("No se ha insertado el Personaje: %s", c));
					} else {
						//IMPORTANTE: El valor del ID del personaje se establece automáticamente al
						//insertarlo en la BBDD. Por lo tanto, después de insertar un personaje, 
						//se recupera de la BBDD para establecer el campo ID en el objeto que está
						//en memoria.
						c.setId(this.getCripticoBySolucion(c.getSolucion()).getId());
						System.out.println(String.format("Se ha insertado el criptico: %s", c));
						// TODO HACERLO DE ESTA FORMA O USAR "SELECT last_insert_rowid()"
					}
				}
				
				System.out.println(String.format("%d cripticos insertados en la BBDD", cripticos.length));
			} catch (Exception ex) {
				System.err.println(String.format("Error al insertar cripticos: %s", ex.getMessage()));
			}
	}
	
	private List<Criptico> loadCSVCripticos() {
		List<Criptico> cripticos = new ArrayList<>();
		
		try (BufferedReader in = new BufferedReader(new FileReader(CSV_CRIPTICOS))) {
			String linea = null;
			Criptico c = null;
			
			while ((linea = in.readLine()) != null) {
				c = Criptico.parseCSV(linea);
				
				if (c != null) {
					cripticos.add(c);
				}
			}			
			
		} catch (Exception ex) {
			System.err.println(String.format("Error leyendo criptico del CSV: %s", ex.getMessage()));
		}
		
		return cripticos;
	}
	
	private int contarCripticos() {
	    String sql = "SELECT COUNT(*) FROM CRIPTICO;";
	    
	    try (Connection con = DriverManager.getConnection(CONNECTION_STRING);
	         PreparedStatement Pstmt = con.prepareStatement(sql)) {
	    	
	    	ResultSet rs = Pstmt.executeQuery();
	    	
	    	int total = 0;
	        if (rs.next()) {
	            total = rs.getInt(1);
	        }
	        
	        rs.close();
	        return total;
	        
	    } catch (SQLException e) {
	        System.err.println("Error al contar crípticos: " + e.getMessage());
	    }
	    return 0;
	}
	
	public void inicializarTablaCriptico() {
		if (contarCripticos() == 0) {
	        List<Criptico> cripticos = this.loadCSVCripticos();
	        this.insertarCripticos(cripticos.toArray(new Criptico[0]));
	    }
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
	
	
	//CODIGO COPIADO PARA PODER METER PARTIDAS TERMINADAS
	public int crearPartida(int tiempoTotal, Dificultad dificultad, String nombreJugador,
	        LocalDateTime fechaInicio, LocalDateTime fechaFin, boolean saltarIntro, TipoFinal tipoFinal,
	        int idCriptico, int idPendrive, boolean completada, int tiempoJugado) {
		
		int idPartida = -1;
		
		try (Connection con = DriverManager.getConnection(CONNECTION_STRING)) {
			PreparedStatement pstmt = con.prepareStatement("PRAGMA foreign_keys = ON");
			pstmt.execute();
			pstmt.close();
			
			String sqlPartida="INSERT INTO PARTIDA (ID_PD, ID_CR, TIEMPO_TOTAL, DIFICULTAD, TIEMPO_JUGADO,COMPLETADA, "
					+ "NOMBRE_JUGADOR, FECHA_INICIO, FECHA_FIN, SALTAR_INTRO, TIPO_FINAL) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?)";
			
			pstmt=con.prepareStatement(sqlPartida);
			pstmt.setInt(1,idPendrive);
			pstmt.setInt(2, idCriptico);
			pstmt.setInt(3, tiempoTotal);
			pstmt.setString(4, dificultad.name());
			pstmt.setInt(5, tiempoJugado);
			pstmt.setBoolean(6, completada);
			pstmt.setString(7,nombreJugador);
			pstmt.setString(8, fechaInicio.toString());
			pstmt.setString(9, fechaFin.toString());
			pstmt.setBoolean(10, saltarIntro);
			pstmt.setString(11,tipoFinal.name());
			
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


	public int crearPendrive(EstadoDocumento doc_armas_sis, EstadoDocumento doc_armas_fj, EstadoDocumento doc_asesinatos,
			EstadoDocumento doc_corruptos, EstadoDocumento doc_expediente_jefe) {
		
		int idPendrive = -1;
		
		try (Connection con = DriverManager.getConnection(CONNECTION_STRING)) {
			PreparedStatement pstmt = con.prepareStatement("PRAGMA foreign_keys = ON");
			pstmt.execute();
			pstmt.close();
			
			String sqlPartida="INSERT INTO PENDRIVE (DOC_ARMAS_SIS, DOC_ARMAS_FJ, DOC_ASESINATOS, DOC_CORRUPTOS, DOC_EXPEDIENTE_JEFE)"
					+ " VALUES (?, ?, ?, ?, ?)";
			
			pstmt=con.prepareStatement(sqlPartida);
			pstmt.setString(1, doc_armas_sis.toString());
			pstmt.setString(2,doc_armas_fj.toString());
			pstmt.setString(3, doc_asesinatos.toString());
			pstmt.setString(4, doc_corruptos.toString());
			pstmt.setString(5, doc_expediente_jefe.toString());
			
			int filas=pstmt.executeUpdate();
			pstmt.close();
			
			//REVISAR ID PARTIDA
			if (filas==1) {
				pstmt = con.prepareStatement("SELECT last_insert_rowid()");//Se recupera el id que la BBDD le ha asignado a la partida
				ResultSet rs = pstmt.executeQuery();
				rs.next();
				idPendrive= rs.getInt(1);
				rs.close();
				pstmt.close();
				System.out.format("\n - Pendrive creada con ID: %s",idPendrive);
			} else {
				System.out.format("\n - No se ha creado la pendrive");
			}
			

		} catch (Exception ex) {
			System.err.format("\n* Error al crear la perndrive: %s", ex.getMessage());
			ex.printStackTrace();
		}

		return idPendrive;
	}
	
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
						int idPendrive = resultado.getInt("ID_PD");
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
						
						Pendrive pendrive = cargarPendrive(idPendrive);
				
						Partida partida = new Partida(tiempo_total, dificultad, tiempoJugado, completada, 
								nombre, fechaInicio, fechaFin, saltarIntro, tipoFinal, pendrive, idCrip, idPartida);
						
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
		
	public Pendrive cargarPendrive (int idPendrive) {
		String sentencia = "SELECT * FROM PENDRIVE WHERE ID_PD = ?";
		Pendrive pendrive = null;

		try (Connection con = DriverManager.getConnection(CONNECTION_STRING);
				Statement stmt = con.createStatement()) {
				
				stmt.execute("PRAGMA foreign_keys = ON");
				
				try(PreparedStatement pstmt = con.prepareStatement(sentencia)){
					pstmt.setInt(1, idPendrive);
					
					ResultSet resultado = pstmt.executeQuery();
					EstadoDocumento doc_armas_sis = EstadoDocumento.valueOf(resultado.getString("DOC_ARMAS_SIS"));
					EstadoDocumento doc_armas_fj = EstadoDocumento.valueOf(resultado.getString("DOC_ARMAS_FJ"));
					EstadoDocumento doc_asesinatos = EstadoDocumento.valueOf(resultado.getString("DOC_ASESINATOS"));
					EstadoDocumento doc_corruptos = EstadoDocumento.valueOf(resultado.getString("DOC_CORRUPTOS"));
					EstadoDocumento doc_expediente_jefe = EstadoDocumento.valueOf(resultado.getString("DOC_EXPEDIENTE_JEFE"));
					pendrive = new Pendrive(doc_armas_sis, doc_armas_fj,  doc_asesinatos,
												doc_corruptos,  doc_expediente_jefe);
					
				}
					
				catch(SQLException e) {
					System.err.format("[DB] Error al cargar las partidas: %s\n", e.getMessage());
				}
				
			} catch (SQLException e) {
				System.err.format("[DB] Error al crear tablas: %s\n", e.getMessage());
			}
		return pendrive;
		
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
	            
	            pstmt.setInt(5, partida.getIdPartida()); 
	            

	            int filas = pstmt.executeUpdate();
	            if (filas == 1) {
	                System.out.format("\n - Partida con ID %d guardada correctamente.\n",partida.getIdPartida());
	            } else {
	                System.out.format("\n - No se encontró ninguna partida con ID %d para guardar.\n", partida.getIdPartida() );
	            }
	        
	        }

	        Pendrive pen=partida.getPendrive();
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

	    } catch (SQLException e) {
	        System.err.format("[DB] Error al guardar la partida: %s\n", e.getMessage());
	        e.printStackTrace();
	    }
				
		
	}
	
	//CODIGO DE LA IA (ES PARA PRUEBAS)
	public void borrarPartidasYPendrives() {
	    try (Connection con = DriverManager.getConnection(CONNECTION_STRING);
	         Statement stmt = con.createStatement()) {

	        stmt.execute("PRAGMA foreign_keys = ON");

	        stmt.executeUpdate("DELETE FROM PARTIDA");
	        stmt.executeUpdate("DELETE FROM PENDRIVE");

	        stmt.executeUpdate("DELETE FROM sqlite_sequence WHERE name='PARTIDA'");
	        stmt.executeUpdate("DELETE FROM sqlite_sequence WHERE name='PENDRIVE'");

	        System.out.println("Se han borrado las partidas y los pendrives");

	    } catch (SQLException e) {
	        System.err.println("Error al borrar datos: " + e.getMessage());
	    }
	}
	
	
	
	public void borrarPartida(Partida p) {
		try(Connection con =DriverManager.getConnection(CONNECTION_STRING)){
			
			//Claves externas
			PreparedStatement pstmt = con.prepareStatement("PRAGMA foreign_keys = ON");
			pstmt.execute();
			pstmt.close();
			
			
			//ID pendrive
			String sqlId="SELECT ID_PD FROM PARTIDA WHERE ID_PART=?";
			pstmt=con.prepareStatement(sqlId);
			
			pstmt.setInt(1, p.getIdPartida());
			ResultSet rs = pstmt.executeQuery();

			if (!rs.next()) {
				System.err.format("\n* No existe la partida con ID %d", p.getIdPartida());
				rs.close();
				pstmt.close();
				return;
			}
			int idPendrive = rs.getInt("ID_PD");
			rs.close();
			pstmt.close();
			
			//Borrar partida
			String sqlPartida="DELETE FROM PARTIDA WHERE ID_PART=?";
			pstmt=con.prepareStatement(sqlPartida);
			pstmt.setInt(1, p.getIdPartida());
			int filas=pstmt.executeUpdate();
			pstmt.close();
			System.out.format("\n- Se han borrado %d partida", filas);


			//Borrar pendrive 
			String sqlPendrive="DELETE FROM PENDRIVE WHERE ID_PD=?"
					+ "AND NOT EXISTS (SELECT 1 FROM PARTIDA WHERE ID_PD=?)";
			pstmt=con.prepareStatement(sqlPendrive);
			pstmt.setInt(1, idPendrive);
			pstmt.setInt(2, idPendrive);
			filas = pstmt.executeUpdate();
			pstmt.close();
			System.out.format("\n- Se han borrado %d pendrive", filas);
			
			
		} catch (SQLException e) {
			
			System.err.println("Error al borrar datos: " + e.getMessage());
		}
	}
	
	
	
	public void crearPartida(Partida p) {
		crearPartida(p.getTiempoTotal(), p.getDificultad(), p.getNombreJugador(), p.getFechaInicio(),
				p.getFechaFin(), p.isSaltarIntro(), p.getTipoFinal(), p.getIdCriptico(), 
				p.getPendrive().getIdPendrive(), p.isCompletada(), p.getTiempoJugado());
	}

	public void insertarPartidasTerminadas() {
		//------------ Partidas generadas por la IA a modo de prueba:
		Pendrive pd = new Pendrive();

		Partida[] partidasPrueba = {
		    new Partida(Dificultad.FACIL.getTiempo(), Dificultad.FACIL, 2540, true, "Leire",
		            LocalDateTime.now().minusDays(10), LocalDateTime.now().minusDays(10).plusSeconds(2540),
		            false, TipoFinal.FUGA, pd, 1, 1),

		    new Partida(Dificultad.MEDIA.getTiempo(), Dificultad.MEDIA, 3120, true, "Jon",
		            LocalDateTime.now().minusDays(8), LocalDateTime.now().minusDays(8).plusSeconds(3120),
		            true, TipoFinal.SIS, pd, 2, 2),

		    new Partida(Dificultad.MEDIA.getTiempo(), Dificultad.MEDIA, 3485, true, "Ane",
		            LocalDateTime.now().minusDays(7), LocalDateTime.now().minusDays(7).plusSeconds(3485),
		            false, TipoFinal.VIRUS, pd, 3, 3),

		    new Partida(Dificultad.DIFICIL.getTiempo(), Dificultad.DIFICIL, 1580, true, "Naroa",
		            LocalDateTime.now().minusDays(6), LocalDateTime.now().minusDays(6).plusSeconds(1580),
		            false, TipoFinal.FUGA, pd, 4, 4),

		    new Partida(Dificultad.DIFICIL.getTiempo(), Dificultad.DIFICIL, 1650, true, "Unai",
		            LocalDateTime.now().minusDays(5), LocalDateTime.now().minusDays(5).plusSeconds(1650),
		            true, TipoFinal.SIS, pd, 5, 5),

		    new Partida(Dificultad.MEDIA.getTiempo(), Dificultad.MEDIA, 4100, true, "Mikel",
		            LocalDateTime.now().minusDays(4), LocalDateTime.now().minusDays(4).plusSeconds(4100),
		            false, TipoFinal.CARCEL, pd, 6, 6),

		    new Partida(Dificultad.FACIL.getTiempo(), Dificultad.FACIL, 5200, true, "Maialen",
		            LocalDateTime.now().minusDays(3), LocalDateTime.now().minusDays(3).plusSeconds(5200),
		            false, TipoFinal.MUERTE, pd, 7, 7),

		    new Partida(Dificultad.DIFICIL.getTiempo(), Dificultad.DIFICIL, 1755, true, "Iker",
		            LocalDateTime.now().minusDays(2), LocalDateTime.now().minusDays(2).plusSeconds(1755),
		            false, TipoFinal.VIRUS, pd, 8, 8)
		};
		//-------------------------------------------------------------
		
		for (Partida p: partidasPrueba) {
			this.crearPartida(p);			
		}
	}
	

}
