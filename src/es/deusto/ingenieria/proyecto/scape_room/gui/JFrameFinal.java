package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import es.deusto.ingenieria.proyecto.scape_room.domain.TipoFinal;

public class JFrameFinal extends JFrame{

	private static final long serialVersionUID = 1L;
	
	private TipoFinal tFinal;
	
	private JButton bTerminar;
	private JPanel panelPrincipal;
	private JPanel panelVinneta;
	private JPanel panelTexto;
	
	private Thread hilo;
	

	public JFrameFinal() {
		panelPrincipal = new JPanel(new BorderLayout());
		
		panelVinneta = new JPanel(new GridLayout(2,2,30,30));
		
		panelTexto = new JPanel(new BorderLayout());
		
		
		JLabel labelFondo = new JLabel();
		labelFondo.setIcon(tFinal.getFondo());
		labelFondo.setLayout(new FlowLayout());
		labelFondo.add(panelPrincipal);
		
		eventos();
		this.setUndecorated(true);
		this.setContentPane(labelFondo);
		this.setSize(new Dimension(700,400));
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.setVisible(true);
		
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
						panelVinneta.revalidate();
						panelVinneta.repaint();
					});
					
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						return;
					}
				}
			}
			
		};
		hilo.start();
	}
	
	private void eventos() {
		bTerminar.addActionListener(e -> {
			this.dispose();
			//actualizar ranking y abrir?
		});
	}
	
	public static void main(String[] args) {
		JFrameFinal fin = new JFrameFinal();
	}
	
}
