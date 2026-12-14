package es.deusto.ingenieria.proyecto.scape_room.domain;

import java.awt.Color;

public class Corrupto {

	private String nombre;
	private String apellido;
	private String alias;
	private Oficio oficio;
	private String organismmo;
	private double dineroImplicado;
	private Estado estado;
	private DelitoPrincipal delitoPrincipal;
	
	public enum Oficio {
		POLICIA
		("images/corruptos/policia.png"),
		ABOGADO
		("images/corruptos/abogado.png"),
		JUEZ
		("images/corruptos/juez.png"),
		FISCAL
		("images/corruptos/fiscal.png"),
		POLITICO
		("images/corruptos/politico.png"),
		EMPRESARIO
		("images/corruptos/empresario.png"),
		FUNCIONARIO
		("images/corruptos/funcionario.png");
		
		private final String rutaImagen;
		
		Oficio(String rutaImagen) {
			this.rutaImagen = rutaImagen;
		}

		public String getRutaImagen() {
			return rutaImagen;
		}
		
	}
	
	public enum Estado {
		ACTIVO
		("images/corruptos/activo.png", 
				new Color(78, 167, 46)),
		BAJO_VIGILANCIA
		("images/corruptos/bajoVigilancia.png",
				new Color(79, 238, 0)),
		INVESTIGADO
		("images/corruptos/investigado.png",
				new Color(181, 237, 1)),
		COMPROMETIDO
		("images/corruptos/comprometido.png",
				new Color(238, 238, 0)),
		DETENIDO
		("images/corruptos/detenido.png",
				new Color(238, 255, 0)),
		ELIMINADO
		("images/corruptos/eliminado.png",
				new Color(238, 96, 0)),
		FUGITIVO
		("images/corruptos/fugitivo.png",
				new Color(238, 0, 0));
		
private final String rutaImagen;
private final Color color;
		
		Estado(String rutaImagen, Color color) {
			this.rutaImagen = rutaImagen;
			this.color = color;
		}

		public Color getColor() {
			return color;
		}
		
		public String getRutaImagen() {
			return rutaImagen;
		}
	}
	
	public enum DelitoPrincipal {
		SOBORNO,
		BLANQUEO,
		CHANTAJE,
		EXTORSION,
		FRAUDE,
		ENCUBRIMIENTO,
		TRAFICO_INFLUENCIAS,
		MALVERSACION
	}

	public Corrupto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Corrupto(String nombre, String apellido, String alias, Oficio oficio, String organismmo,
			double dineroImplicado, Estado estado, DelitoPrincipal delitoPrincipal) {
		super();
		this.nombre = nombre;
		this.apellido = apellido;
		this.alias = alias;
		this.oficio = oficio;
		this.organismmo = organismmo;
		this.dineroImplicado = dineroImplicado;
		this.estado = estado;
		this.delitoPrincipal = delitoPrincipal;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getAlias() {
		return alias;
	}

	public void setAlias(String alias) {
		this.alias = alias;
	}

	public Oficio getOficio() {
		return oficio;
	}

	public void setOficio(Oficio oficio) {
		this.oficio = oficio;
	}

	public String getOrganismmo() {
		return organismmo;
	}

	public void setOrganismmo(String organismmo) {
		this.organismmo = organismmo;
	}

	public double getDineroImplicado() {
		return dineroImplicado;
	}

	public void setDineroImplicado(double dineroImplicado) {
		this.dineroImplicado = dineroImplicado;
	}

	public Estado getEstado() {
		return estado;
	}

	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	public DelitoPrincipal getDelitoPrincipal() {
		return delitoPrincipal;
	}

	public void setDelitoPrincipal(DelitoPrincipal delitoPrincipal) {
		this.delitoPrincipal = delitoPrincipal;
	}

	@Override
	public String toString() {
		return "Corrupto [nombre=" + nombre + ", apellido=" + apellido + ", alias=" + alias + ", oficio=" + oficio
				+ ", organismmo=" + organismmo + ", dineroImplicado=" + dineroImplicado + ", estado=" + estado
				+ ", delitoPrincipal=" + delitoPrincipal + "]";
	}

}
