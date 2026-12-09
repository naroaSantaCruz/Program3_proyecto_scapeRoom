package es.deusto.ingenieria.proyecto.scape_room.gui.components;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.swing.table.AbstractTableModel;

import es.deusto.ingenieria.proyecto.scape_room.domain.Corrupto;

public class JTableModelCorruptos extends AbstractTableModel{

	private static final long serialVersionUID = 1L;
	
	private String[] header = {"NOMBRE", "APELLIDO", "ALIAS", "OFICIO", "ORGANISMO", "DINERO IMPLICADO", "ESTADO", "DELITO PRINCIPAL"};
	private List<Corrupto> listaCorruptos = new ArrayList<Corrupto>();
	
	public JTableModelCorruptos(String rutaCorruptos) {
		File fich = new File(rutaCorruptos);
		try {
			Scanner leer = new Scanner(fich);
			while (leer.hasNextLine()) {
				String[] datos = leer.nextLine().split(";");
				Corrupto corrry = new Corrupto(datos[0], datos[1], datos[2], Corrupto.Oficio.valueOf(datos[3]), datos[4],
						Double.valueOf(datos[5]), Corrupto.Estado.valueOf(datos[6]),Corrupto.DelitoPrincipal.valueOf(datos[7]));
				this.listaCorruptos.add(corrry);
			}
			leer.close();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

	@Override
	public int getRowCount() {
		
		return listaCorruptos.size();
	}

	@Override
	public int getColumnCount() {
		
		return header.length;
	}

	@Override
	public String getColumnName(int column) {
		
		return header[column];
	}

	@Override
	public Object getValueAt(int r, int c) {
		Corrupto corru = listaCorruptos.get(r);
		switch (c) {
		case 0:
			return corru.getNombre();
		case 1:
			return corru.getApellido();
		case 2:
			return corru.getAlias();
		case 3:
			return corru.getOficio();
		case 4:
			return corru.getOrganismmo();
		case 5:
			return corru.getDineroImplicado();
		case 6:
			return corru.getEstado();
		case 7:
			return corru.getDelitoPrincipal();			

		default:
			return null;
		}
	}

}
