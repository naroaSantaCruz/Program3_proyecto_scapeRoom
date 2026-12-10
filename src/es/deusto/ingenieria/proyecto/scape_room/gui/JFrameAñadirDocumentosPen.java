package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import es.deusto.ingenieria.proyecto.scape_room.domain.EstadoDocumento;
import es.deusto.ingenieria.proyecto.scape_room.domain.Pendrive;

public class JFrameAñadirDocumentosPen extends JFrame{

	private static final long serialVersionUID = 1L;
	private static final String [] nombres= {"doc_armas_sis", "doc_armas_fj", "doc_asesinatos", 
			"doc_corruptos", "doc_expediente_jefe"};
	private Pendrive pendrive;
	private JPanel pPrincipal;
	private JPanel pArriba;
	private JLabel lblArribaIzquierda;
	private JLabel lblArribaDerecha;
	private JPanel pCentro;
	private JPanel pCentroIzquierda;
	private JPanel pCentroDerecha;
	private JPanel pAbajo;
	private JButton bAñadirEliminar;
	private JCheckBox[] checks = new JCheckBox[nombres.length]; //TODO asi NOOOO

	public JFrameAñadirDocumentosPen(Pendrive pendrive) {
		// TODO Auto-generated constructor stub
		this.pendrive=pendrive;
		crearPaneles();
		configurarVentana();
		rellenarColumnas();
		
		
	}
	
	
	public void crearPaneles() {
		pPrincipal=new JPanel(new BorderLayout());
		pArriba=new JPanel(new GridLayout());
		lblArribaIzquierda=new JLabel("Archivos", SwingConstants.CENTER);
		lblArribaDerecha=new JLabel("Pendrive",SwingConstants.CENTER);
		pArriba.add(lblArribaIzquierda);
		pArriba.add(lblArribaDerecha);
		
		
		
		pCentro=new JPanel(new GridLayout());
		pCentroIzquierda=new JPanel(new GridLayout(0,1));
		pCentroDerecha=new JPanel(new GridLayout(0,1));
		pAbajo=new JPanel(new FlowLayout());
		
		pCentro.add(pCentroIzquierda);
		pCentro.add(pCentroDerecha);
		
		bAñadirEliminar=new JButton();
		pAbajo.add(bAñadirEliminar);
		
		pPrincipal.add(pArriba,BorderLayout.NORTH);
		pPrincipal.add(pCentro,BorderLayout.CENTER);
		pPrincipal.add(pAbajo,BorderLayout.SOUTH);
		
		
		
		this.add(pPrincipal);
	}
	
	private EstadoDocumento getEstado(int i) {
		switch (i) {
		case 0: return pendrive.getEstado_armas_sis();
		case 1: return pendrive.getEstado_armas_fj();
		case 2: return pendrive.getEstado_asesinatos();
		case 3: return pendrive.getEstado_corruptos();
		default: return pendrive.getEstado_expediente_jefe();
		}
	}
	
	
	private void rellenarColumnas() {
		for (int i = 0; i < nombres.length; i++) {
			EstadoDocumento estado = getEstado(i);

			if (estado == EstadoDocumento.CONSEGUIDO) {
				checks[i] = new JCheckBox(nombres[i]);
				pCentroIzquierda.add(checks[i]);
			} else if (estado == EstadoDocumento.GUARDADO) {
				checks[i] = new JCheckBox(nombres[i]);
				pCentroDerecha.add(checks[i]);
			}
			// si está BLOQUEADO no se hace nada
		}
	}
	
	
	
	
	private void configurarVentana() {
		this.setTitle("Pendrive");
		this.setSize(520, 380);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setVisible(true);
	}

	
	public static void main(String[] args) {
		Pendrive prueba = new Pendrive(
				EstadoDocumento.CONSEGUIDO,   // armas SIS
				EstadoDocumento.GUARDADO,     // armas FJ
				EstadoDocumento.BLOQUEADO,    // asesinatos
				EstadoDocumento.CONSEGUIDO,   // corruptos
				EstadoDocumento.BLOQUEADO);   // expediente del jefe

		new JFrameAñadirDocumentosPen(prueba);
	}
	
}
