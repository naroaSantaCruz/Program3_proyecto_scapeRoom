package es.deusto.ingenieria.proyecto.scape_room.domain;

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
		POLICIA,
		ABOGADO,
		JUEZ,
		FISCAL,
		POLITICO,
		EMPRESARIO,
		FUNCIONARIO
	}
	
	public enum Estado {
		ACTIVO,
		BAJO_VIGILANCIA,
		INVESTIGADO,
		COMPROMETIDO,
		DETENIDO,
		ELIMINADO,
		FUGITIVO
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
