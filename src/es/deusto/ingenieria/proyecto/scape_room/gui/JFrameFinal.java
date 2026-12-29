package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Toolkit;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import es.deusto.ingenieria.proyecto.scape_room.domain.TipoFinal;
import es.deusto.ingenieria.proyecto.scape_room.gui.components.JBotonLore;

public class JFrameFinal extends JFrame{

	private static final long serialVersionUID = 1L;
	
	private TipoFinal tFinal;
	
	private JButton bTerminar;
	private JPanel panelPrincipal;
	private JPanel panelVinneta;
	private JPanel panelTexto;
	
	private Thread hilo;
	private String rutaCsv = "documents/tiposFinal.csv";
	

	public JFrameFinal(TipoFinal tFinal) {
		this.tFinal = tFinal;
		panelPrincipal = new JPanel(new BorderLayout());
		panelPrincipal.setOpaque(false);
		
		panelVinneta = new JPanel(new GridLayout(1,4,30,30));
		panelVinneta.setOpaque(false);
		
		panelTexto = new JPanel(new BorderLayout());
		panelTexto.setOpaque(false);
		JLabel descripcionFin = new JLabel();
		JLabel icono = new JLabel();
		bTerminar = new JBotonLore("Terminar");
		
		String decr = buscarDescripcion();
		descripcionFin.setText(decr);
		descripcionFin.setHorizontalAlignment(SwingConstants.CENTER);
		descripcionFin.setForeground(Color.WHITE);
		descripcionFin.setFont(new Font("Monospaced", Font.PLAIN, 14));
		icono.setIcon(this.tFinal.getIcon());
		icono.setHorizontalAlignment(SwingConstants.CENTER);
		
		panelTexto.add(icono, BorderLayout.NORTH);
		panelTexto.add(descripcionFin, BorderLayout.CENTER);
		panelTexto.add(bTerminar, BorderLayout.SOUTH);
		panelTexto.setVisible(false);
		panelTexto.setBorder(new EmptyBorder(20,0,0,0));
		
		panelPrincipal.add(panelVinneta, BorderLayout.CENTER);
		panelPrincipal.add(panelTexto, BorderLayout.SOUTH);
		panelPrincipal.setBorder(BorderFactory.createEmptyBorder(100,80,80,80));
		
		JLabel labelFondo = new JLabel();
		labelFondo.setIcon(escalarImagen(this.tFinal.getFondo()));
		labelFondo.setLayout(new FlowLayout());
		labelFondo.add(panelPrincipal);
		
		eventos();
		this.setUndecorated(true);
		this.setContentPane(labelFondo);
		this.setExtendedState(JFrame.MAXIMIZED_BOTH);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.setVisible(true);
		
		añadirVinnetasThread();
		
	}
	
	private void añadirVinnetasThread() {
		hilo = new Thread() {
			@Override
			public void run() {
				
				for(String rutaVin: tFinal.vinnetasFinal()) {
					
					SwingUtilities.invokeLater(() -> {
						JLabel vin = new JLabel();
						vin.setIcon(new ImageIcon(rutaVin));
						panelVinneta.add(vin);
						panelVinneta.revalidate(); //uso de IA (Claude)
						panelVinneta.repaint();
					});
					
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						return;
					}
				}
				
				SwingUtilities.invokeLater(() -> {
					panelTexto.setVisible(true);
					panelTexto.revalidate();
					panelTexto.repaint();
				});
			}
			
		};
		hilo.start();
	}
	
	private String buscarDescripcion() {
		String descripcion = null;
		File decrCsv = new File(rutaCsv);
		try {
			Scanner leerCsv = new Scanner(decrCsv);
			Boolean encontrado = false;
			while (leerCsv.hasNextLine() && encontrado.equals(false)) {
				String[] datos = leerCsv.next().split(";");
				TipoFinal tipo = TipoFinal.valueOf(datos[0].toString().toUpperCase());
				if(tipo instanceof TipoFinal && tipo.equals(this.tFinal)) {
					descripcion = datos[1];
					encontrado = true;
				}
			}
			leerCsv.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return descripcion;
	}
	
	private void eventos() {
		bTerminar.addActionListener(e -> {
			this.dispose();
			//actualizar ranking y abrir?
		});
	}
	
	//IA:
	private ImageIcon escalarImagen (ImageIcon icono) {
		Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();

		int ancho = pantalla.width;
		int alto = pantalla.height;
		Image imagenEscalada = icono.getImage().getScaledInstance(
			    ancho,
			    alto,
			    Image.SCALE_SMOOTH
			);

			ImageIcon iconoEscalado = new ImageIcon(imagenEscalada);
			return iconoEscalado;
	}
	
	public static void main(String[] args) {
		JFrameFinal fin = new JFrameFinal(TipoFinal.SIS);
	}
	
}
