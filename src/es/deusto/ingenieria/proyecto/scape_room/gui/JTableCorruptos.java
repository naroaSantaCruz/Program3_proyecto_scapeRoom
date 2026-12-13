package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;

import es.deusto.ingenieria.proyecto.scape_room.domain.Asesinato;
import es.deusto.ingenieria.proyecto.scape_room.domain.Corrupto;
import es.deusto.ingenieria.proyecto.scape_room.domain.Corrupto.Oficio;
import es.deusto.ingenieria.proyecto.scape_room.gui.components.JTableModelCorruptos;

public class JTableCorruptos extends JFrame{

	private static final long serialVersionUID = 1L;
	
	private String rutaCsvCorruptos = "documents/corruptos.csv";
	private JTable tabla;
	
	private Font fuenteHeaders = new Font("Arial",Font.BOLD,17);
	private Font fuenteTexto = new Font("Arial",Font.BOLD,14);

	public JTableCorruptos() {
		JTableModelCorruptos model = new JTableModelCorruptos(rutaCsvCorruptos);
		tabla = new JTable(model);
		
		JScrollPane scrollPanel = new JScrollPane(tabla);
		
		DefaultTableCellRenderer renderer = new DefaultTableCellRenderer() {
			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
					boolean hasFocus, int row, int column) {
				JLabel result = new JLabel(value.toString());
				result.setFont(fuenteTexto);
				result.setForeground(new Color(218, 218, 222));
				result.setHorizontalAlignment(JLabel.CENTER);
				result.setOpaque(true);
				
				if ( row % 2 == 0 ) {
					result.setBackground(new Color(26, 26, 28));
				} else {
					result.setBackground(new Color(38, 38, 42));
				}
				
				switch (column) {
				case 2:
					result.setForeground(new Color(189, 135, 31));
					break;
					
				case 3:
					JPanel panel = new JPanel(new BorderLayout());
					panel.setOpaque(true);
					panel.setBorder(new EmptyBorder(10,10,10,10));
					
					Corrupto.Oficio oficio = (Corrupto.Oficio) value;
					ImageIcon foto1 = new ImageIcon(oficio.getRutaImagen());
					Image redi = foto1.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
					ImageIcon foto2 = new ImageIcon(redi);
					
					JLabel logo = new JLabel();
					logo.setIcon(foto2);
					logo.setOpaque(false);
					
					JLabel ofiText = new JLabel(value.toString());
					ofiText.setBorder(new EmptyBorder(5,5,5,5));
					ofiText.setOpaque(false);
					ofiText.setFont(fuenteTexto);
					ofiText.setForeground(new Color(164, 128, 212));
					
					panel.add(logo, BorderLayout.WEST);
					panel.add(ofiText, BorderLayout.CENTER);
					
					if ( row % 2 == 0 ) {
						panel.setBackground(new Color(26, 26, 28));
					} else {
						panel.setBackground(new Color(38, 38, 42));
					}
					
					return panel;
					
				case 5:
					result.setText(value.toString() + " €");
					break;
					
				case 6:
					JPanel panelE = new JPanel(new GridLayout(2,1));
					panelE.setOpaque(true);
					panelE.setBorder(new EmptyBorder(10,10,10,10));
					
					Corrupto.Estado estado = (Corrupto.Estado) value;
					ImageIcon foto = new ImageIcon(estado.getRutaImagen());
					Image rediE = foto.getImage().getScaledInstance(70, 70, Image.SCALE_SMOOTH);
					ImageIcon gradoE = new ImageIcon(rediE);
					
					JLabel grado = new JLabel();
					grado.setIcon(gradoE);
					grado.setOpaque(false);
					grado.setHorizontalAlignment(SwingConstants.CENTER);
					
					JLabel EText = new JLabel(value.toString());
					EText.setBorder(new EmptyBorder(5,5,5,5));
					EText.setOpaque(false);
					EText.setFont(fuenteTexto);
					EText.setForeground(estado.getColor());
					EText.setHorizontalAlignment(SwingConstants.CENTER);
					
					panelE.add(grado);
					panelE.add(EText);
					
					if ( row % 2 == 0 ) {
						panelE.setBackground(new Color(26, 26, 28));
					} else {
						panelE.setBackground(new Color(38, 38, 42));
					}
					
					return panelE;				
				case 7:
					result.setText(value.toString().toLowerCase());

				default:
					break;
				}
				
				
				
				return result;
			}
		};
		
		DefaultTableCellRenderer headerRenderer = new DefaultTableCellRenderer() {
			@Override
			public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
					boolean hasFocus, int row, int column) {
				tabla.getTableHeader().setPreferredSize(new Dimension(0,50));
				JLabel titulo = new JLabel(value.toString());
				titulo.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
				titulo.setBorder(BorderFactory.createLineBorder(new Color(87, 52, 140), 4));
				titulo.setBackground(new Color(52, 31, 84));
				titulo.setForeground(new Color(242, 242, 242));
				titulo.setFont(fuenteHeaders);
				titulo.setHorizontalAlignment(JLabel.CENTER);
				titulo.setOpaque(true);
				
				return titulo;
			}
		};
		
		tabla.setSelectionBackground(new Color(135, 32, 44));
		tabla.setSelectionForeground(Color.WHITE);
		tabla.setShowGrid(true);
		tabla.setGridColor(new Color(58, 58, 64));
		tabla.setRowHeight(60);
		tabla.getTableHeader().setDefaultRenderer(headerRenderer);
		tabla.setDefaultRenderer(Object.class, renderer);
		tabla.getColumnModel().getColumn(0).setPreferredWidth(40);
		tabla.getColumnModel().getColumn(1).setPreferredWidth(50);
		tabla.getColumnModel().getColumn(2).setPreferredWidth(40);
		tabla.getColumnModel().getColumn(3).setPreferredWidth(100);
		tabla.getColumnModel().getColumn(4).setPreferredWidth(110);
		tabla.getColumnModel().getColumn(6).setPreferredWidth(110);
		
		this.setTitle("doc_corruptos.table");
		this.setSize(new Dimension(1450,700));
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
