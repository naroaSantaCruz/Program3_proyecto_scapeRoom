package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import es.deusto.ingenieria.proyecto.scape_room.gui.components.JTableModelCorruptos;

public class JTableCorruptos extends JFrame{

	private static final long serialVersionUID = 1L;
	
	private String rutaCsvCorruptos = "documents/corruptos.csv";
	private JTable tabla;

	public JTableCorruptos() {
		JTableModelCorruptos model = new JTableModelCorruptos(rutaCsvCorruptos);
		tabla = new JTable(model);
		
		JScrollPane scrollPanel = new JScrollPane(tabla);
		
		this.setSize(new Dimension(1000,500));
		this.setLayout(new BorderLayout());
		this.add(tabla.getTableHeader(),BorderLayout.NORTH);
		this.add(scrollPanel,BorderLayout.CENTER);
		this.setVisible(true);
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.setLocationRelativeTo(null);
	}
	
	public static void main(String[] args) {
		JTableCorruptos corruptos = new JTableCorruptos();
	}

}
