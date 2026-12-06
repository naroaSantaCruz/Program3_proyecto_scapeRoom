package es.deusto.ingenieria.proyecto.scape_room.domain;

public enum EstadoDocumento {
	CONSEGUIDO, //se ha resuelto el puzzle correspondiente y el documento esta accesible
	BLOQUEADO, //todavia no se ha resuelto el puzzle y por llo tanto el documento sigue bloqueado
	GUARDADO //se ha conseguido el documento y se ha guardado en el pendrive
}
