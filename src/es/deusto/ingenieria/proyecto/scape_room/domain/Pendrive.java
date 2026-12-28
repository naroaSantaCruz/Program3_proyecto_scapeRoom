package es.deusto.ingenieria.proyecto.scape_room.domain;

import java.util.ArrayList;
import java.util.List;

import es.deusto.ingenieria.proyecto.scape_room.db.GestorBD;

public class Pendrive {
	private int idPendrive;
	private EstadoDocumento doc_armas_sis;
	private EstadoDocumento doc_armas_fj;
	private EstadoDocumento doc_asesinatos;
	private EstadoDocumento doc_corruptos;
	private EstadoDocumento doc_expediente_jefe;
	private EstadoDocumento doc_arbol_genealogico;
	
	
	
	public Pendrive() {
		this.doc_armas_sis = EstadoDocumento.BLOQUEADO;
		this.doc_armas_fj = EstadoDocumento.BLOQUEADO;
		this.doc_asesinatos = EstadoDocumento.BLOQUEADO;
		this.doc_corruptos = EstadoDocumento.BLOQUEADO;
		this.doc_expediente_jefe = EstadoDocumento.BLOQUEADO;
		this.doc_arbol_genealogico = EstadoDocumento.CONSEGUIDO;
		this.idPendrive = new GestorBD().crearPendrive(doc_armas_sis, doc_armas_fj, doc_asesinatos, doc_corruptos, doc_expediente_jefe);
	}

	public Pendrive(EstadoDocumento doc_armas_sis, EstadoDocumento doc_armas_fj, EstadoDocumento doc_asesinatos,
			EstadoDocumento doc_corruptos, EstadoDocumento doc_expediente_jefe) {
		super();
		this.doc_armas_sis = doc_armas_sis;
		this.doc_armas_fj = doc_armas_fj;
		this.doc_asesinatos = doc_asesinatos;
		this.doc_corruptos = doc_corruptos;
		this.doc_expediente_jefe = doc_expediente_jefe;
		this.doc_arbol_genealogico = EstadoDocumento.CONSEGUIDO;
		
	}

	//funciones para ver o actualizar los estados (enum) de cada documento
	public EstadoDocumento getEstado_armas_sis() {
		return doc_armas_sis;
	}

	public void actualizarEstado_armas_sis(EstadoDocumento doc_armas_sis) {
		this.doc_armas_sis = doc_armas_sis;
	}
	
	public EstadoDocumento getEstado_armas_fj() {
		return doc_armas_fj;
	}

	public void actualizarEstado_armas_fj(EstadoDocumento doc_armas_fj) {
		this.doc_armas_fj = doc_armas_fj;
	}

	public EstadoDocumento getEstado_asesinatos() {
		return doc_asesinatos;
	}
	
	public void actualizarEstado_asesinatos(EstadoDocumento doc_asesinatos) {
		this.doc_asesinatos = doc_asesinatos;
	}

	public EstadoDocumento getEstado_corruptos() {
		return doc_corruptos;
	}

	public void actualizarEstado_corruptos(EstadoDocumento doc_corruptos) {
		this.doc_corruptos = doc_corruptos;
	}

	public EstadoDocumento getEstado_expediente_jefe() {
		return doc_expediente_jefe;
	}

	public void actualizarEstado_expediente_jefe(EstadoDocumento doc_expediente_jefe) {
		this.doc_expediente_jefe = doc_expediente_jefe;
	}
	
	public EstadoDocumento getEstado_arbol_genealogico() {
		return doc_arbol_genealogico;
	}

	public void actualizarEstado_arbol_genealogico(EstadoDocumento doc_arbol_genealogico) {
		this.doc_arbol_genealogico = doc_arbol_genealogico;
	}
	

	public int getIdPendrive() {
		return idPendrive;
	}

	public void setIdPendrive(int idPendrive) {
		this.idPendrive = idPendrive;
	}

	//funcion que devuelve los documentos que por el momento se han guardado en el pendrive. Para determinar el tipo de final.
	public List<String> getDocumentos_guardados() {
		List<String> docsGuardados = new ArrayList<String>();
		
		if(this.doc_armas_sis.equals(EstadoDocumento.GUARDADO)) docsGuardados.add("doc_armas_sis");
		if(this.doc_armas_fj.equals(EstadoDocumento.GUARDADO)) docsGuardados.add("doc_armas_fj");
		if(this.doc_asesinatos.equals(EstadoDocumento.GUARDADO)) docsGuardados.add("doc_asesinatos");
		if(this.doc_corruptos.equals(EstadoDocumento.GUARDADO)) docsGuardados.add("doc_corruptos");
		if(this.doc_expediente_jefe.equals(EstadoDocumento.GUARDADO)) docsGuardados.add("doc_expediente_jefe");
		if(this.doc_arbol_genealogico.equals(EstadoDocumento.GUARDADO)) docsGuardados.add("doc_arbol_genealogico");
		
		return docsGuardados;
	}
	
	@Override
	public String toString() {
		return "Pendrive [doc_armas_sis=" + doc_armas_sis + ", doc_armas_fj=" + doc_armas_fj + ", doc_asesinatos="
				+ doc_asesinatos + ", doc_corruptos=" + doc_corruptos + ", doc_expediente_jefe=" + doc_expediente_jefe
				+ ", doc_arbol_genealogico=" + doc_arbol_genealogico +"]";
	}
	
	

}
