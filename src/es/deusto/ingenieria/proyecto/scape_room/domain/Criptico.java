package es.deusto.ingenieria.proyecto.scape_room.domain;

public class Criptico {
	
	private int id;
	private String frase;
	private String solucion;
	private String definicion;
	private String indicadores;
	private String rellenos;
	private int numLetras;

	public Criptico(int id, String frase, String solucion, String definicion, String indicadores, String rellenos,
			int numLetras) {
		super();
		this.id = id;
		this.frase = frase;
		this.solucion = solucion;
		this.definicion = definicion;
		this.indicadores = indicadores;
		this.rellenos = rellenos;
		this.numLetras = numLetras;
	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFrase() {
		return frase;
	}

	public void setFrase(String frase) {
		this.frase = frase;
	}

	public String getSolucion() {
		return solucion;
	}

	public void setSolucion(String solucion) {
		this.solucion = solucion;
	}

	public String getDefinicion() {
		return definicion;
	}

	public void setDefinicion(String definicion) {
		this.definicion = definicion;
	}

	public String getIndicadores() {
		return indicadores;
	}

	public void setIndicadores(String indicadores) {
		this.indicadores = indicadores;
	}

	public String getRellenos() {
		return rellenos;
	}

	public void setRellenos(String rellenos) {
		this.rellenos = rellenos;
	}

	public int getNumLetras() {
		return numLetras;
	}

	public void setNumLetras(int numLetras) {
		this.numLetras = numLetras;
	}


	public static Criptico parseCSV(String lineaCSV) {
		if (lineaCSV == null || lineaCSV.trim().isEmpty()) {
	        return null;
	    }
		
	    String[] fragmentos = lineaCSV.split(";", -1);
	    
	    if (fragmentos.length < 6) {
	        return null;
	    }
	    
		Criptico c = null;
		
		if (lineaCSV != null) {
			c = new Criptico(-1,
					fragmentos[0],
					fragmentos[1],
					fragmentos[2],
					fragmentos[3].trim().isEmpty() ? null : fragmentos[3].trim(),
		            fragmentos[4].trim().isEmpty() ? null : fragmentos[4].trim(),
		            		Integer.parseInt(fragmentos[5]));
		}
		
		return c;
	}

	@Override
	public String toString() {
		return String.format("%d,%s;%s;%s:%s;%s;%d", id, frase, solucion, definicion, indicadores, rellenos, numLetras);
	}

	
}
