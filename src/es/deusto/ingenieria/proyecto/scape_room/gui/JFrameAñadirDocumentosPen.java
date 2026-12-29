package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import es.deusto.ingenieria.proyecto.scape_room.db.GestorBD;
import es.deusto.ingenieria.proyecto.scape_room.domain.Dificultad;
import es.deusto.ingenieria.proyecto.scape_room.domain.EstadoDocumento;
import es.deusto.ingenieria.proyecto.scape_room.domain.Partida;
import es.deusto.ingenieria.proyecto.scape_room.domain.Pendrive;

public class JFrameAñadirDocumentosPen extends JFrame{

	private static final long serialVersionUID = 1L;
	private static final String [] nombres= {"DOC_ARMAS_SIS", "DOC_ARMAS_FJ", "DOC_ASESINATOS", 
			"DOC_CORRUPTOS", "DOC_EXPEDIENTE_JEFE"};
	// Estética de explorador de Windows
	private static final Color LINEA = new Color(208, 208, 208);
	private static final Color LINEA_SUAVE = new Color(236, 236, 236);
	private static final Color CABECERA = new Color(243, 243, 243);
	private static final Color TEXTO = new Color(31, 31, 31);
	private static final Font FUENTE = new Font("Segoe UI", Font.PLAIN, 14);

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

	private ImageIcon iconoCarpeta;
	private ImageIcon iconoPendrive;
	private ImageIcon iconoArchivo;
	
	private Partida partida;
	
	private static final Color SELECCION = new Color(205, 232, 255); // azul de selección de Windows
	private static final Color HOVER = new Color(229, 243, 255);     // azul más claro al pasar el ratón

	private int seleccionado = -1;      // número del documento marcado, -1 si no hay ninguno
	private JLabel filaSeleccionada;    // la fila marcada, para poder quitarle el color

	public JFrameAñadirDocumentosPen(Pendrive pendrive) {
		this.pendrive=pendrive;
		crearPaneles();
		rellenarColumnas();
		actualizarBoton();   // al empezar no hay nada marcado, así que el botón sale desactivado
		eventos();
		configurarVentana();
	}
	
	
	public void crearPaneles() {
		iconoCarpeta = icono("images/explorador_archivos/carpeta.png", 22);
		iconoPendrive = icono("images/escritorio/pendrive.png", 22);
		iconoArchivo = icono("images/explorador_archivos/expediente.png", 22);

		pPrincipal=new JPanel(new BorderLayout());
		pPrincipal.setBackground(Color.WHITE);

		// ----- Cabecera: títulos y línea vertical -----
		pArriba=new JPanel(new GridLayout(1, 2));
		pArriba.setBackground(CABECERA);
		pArriba.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, LINEA));

		lblArribaIzquierda=new JLabel("Archivos", iconoCarpeta, SwingConstants.CENTER);
		lblArribaIzquierda.setIconTextGap(8);
		lblArribaIzquierda.setFont(FUENTE.deriveFont(Font.BOLD));
		lblArribaIzquierda.setForeground(TEXTO);
		lblArribaIzquierda.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

		lblArribaDerecha=new JLabel("Pendrive", iconoPendrive, SwingConstants.CENTER);
		lblArribaDerecha.setIconTextGap(8);
		lblArribaDerecha.setFont(FUENTE.deriveFont(Font.BOLD));
		lblArribaDerecha.setForeground(TEXTO);
		lblArribaDerecha.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 1, 0, 0, LINEA),      // la línea vertical
				BorderFactory.createEmptyBorder(10, 0, 10, 0)));

		pArriba.add(lblArribaIzquierda);
		pArriba.add(lblArribaDerecha);

		// ----- Centro: dos columnas. Cada lista va en un contenedor pegado arriba -----
		pCentro=new JPanel(new GridLayout(1, 2));
		pCentroIzquierda=new JPanel(new GridLayout(0,1));
		pCentroDerecha=new JPanel(new GridLayout(0,1));

		JPanel contenedorIzquierda = new JPanel(new BorderLayout());
		contenedorIzquierda.setBackground(Color.WHITE);
		contenedorIzquierda.add(pCentroIzquierda, BorderLayout.NORTH);

		JPanel contenedorDerecha = new JPanel(new BorderLayout());
		contenedorDerecha.setBackground(Color.WHITE);
		contenedorDerecha.setBorder(BorderFactory.createMatteBorder(0, 1, 0, 0, LINEA)); // línea vertical
		contenedorDerecha.add(pCentroDerecha, BorderLayout.NORTH);

		pCentro.add(contenedorIzquierda);
		pCentro.add(contenedorDerecha);

		// ----- Abajo: botón -----
		pAbajo=new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
		pAbajo.setBackground(CABECERA);
		pAbajo.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, LINEA));

		bAñadirEliminar=new JButton("Añadir / Quitar");
		bAñadirEliminar.setFont(FUENTE);
		bAñadirEliminar.setFocusPainted(false);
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
	
	// Cambia el estado de un documento a partir de su nombre
	private void setEstado(String doc, EstadoDocumento estado) {
		switch (doc) {
		case "DOC_ARMAS_SIS":
			pendrive.actualizarEstado_armas_sis(estado);
			break;
		case "DOC_ARMAS_FJ":
			pendrive.actualizarEstado_armas_fj(estado);
			break;
		case "DOC_ASESINATOS":
			pendrive.actualizarEstado_asesinatos(estado);
			break;
		case "DOC_CORRUPTOS":
			pendrive.actualizarEstado_corruptos(estado);
			break;
		case "DOC_EXPEDIENTE_JEFE":
			pendrive.actualizarEstado_expediente_jefe(estado);
			break;
		default:
			break;
		}
	}
	private void rellenarColumnas() {
		for (int i = 0; i < nombres.length; i++) {
			EstadoDocumento estado = getEstado(i);

			if (estado == EstadoDocumento.CONSEGUIDO) {
				pCentroIzquierda.add(crearFila(i));
			} else if (estado == EstadoDocumento.GUARDADO) {
				pCentroDerecha.add(crearFila(i));
			}
			// si está BLOQUEADO no aparece
		}

		// Mensaje si una columna se queda vacía
		if (pCentroIzquierda.getComponentCount() == 0) {
			pCentroIzquierda.add(crearVacia("No hay archivos"));
		}
		if (pCentroDerecha.getComponentCount() == 0) {
			pCentroDerecha.add(crearVacia("Pendrive vacío"));
		}
	}

	// Una fila de la lista: icono + nombre + línea fina debajo
	private JLabel crearFila(int i) {
		JLabel fila = new JLabel(nombres[i], iconoArchivo, SwingConstants.LEFT);
		fila.setIconTextGap(10);
		fila.setFont(FUENTE);
		fila.setForeground(TEXTO);
		fila.setOpaque(true);
		fila.setBackground(Color.white);
		fila.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createMatteBorder(0, 0, 1, 0, LINEA_SUAVE),
				BorderFactory.createEmptyBorder(8, 16, 8, 16)));
		
		
		fila.addMouseListener(new MouseAdapter() {

			@Override
			public void mouseClicked(MouseEvent e) {
				// TODO Auto-generated method stub
				selecionar(i,fila);
			}

			@Override
			public void mouseEntered(MouseEvent e) {
				// TODO Auto-generated method stub
				if(fila!=filaSeleccionada) {
					fila.setBackground(HOVER);				}
			}

			@Override
			public void mouseExited(MouseEvent e) {
				// TODO Auto-generated method stub
				if (fila != filaSeleccionada) {
					fila.setBackground(Color.WHITE);
				}
			}
		});
		
		
		
		return fila;
	}

	private JLabel crearVacia(String texto) {
		JLabel vacia = new JLabel(texto, SwingConstants.CENTER);
		vacia.setFont(FUENTE.deriveFont(Font.ITALIC));
		vacia.setForeground(Color.GRAY);
		vacia.setBorder(BorderFactory.createEmptyBorder(14, 0, 14, 0));
		return vacia;
	}

	// Carga una imagen y la escala a tam x tam
	private ImageIcon icono(String ruta, int tam) {
		return new ImageIcon(new ImageIcon(ruta).getImage()
				.getScaledInstance(tam, tam, Image.SCALE_SMOOTH));
	}
	
	
	private void selecionar(int i, JLabel fila) {
		if (filaSeleccionada != null) {
			filaSeleccionada.setBackground(Color.WHITE);
		}

		if (fila == filaSeleccionada) { // segundo clic sobre la misma: se desmarca
			seleccionado = -1;
			filaSeleccionada = null;
		} else {
			seleccionado = i;
			filaSeleccionada = fila;
			fila.setBackground(SELECCION);
		}
		actualizarBoton();
	}
	
	
	
	private void actualizarBoton() {
		if (seleccionado == -1) {
			bAñadirEliminar.setEnabled(false);
			bAñadirEliminar.setText("Añadir / Quitar");
		} else if (getEstado(seleccionado) == EstadoDocumento.CONSEGUIDO) {
			bAñadirEliminar.setEnabled(true);
			bAñadirEliminar.setText("Añadir al pendrive");
		} else {
			bAñadirEliminar.setEnabled(true);
			bAñadirEliminar.setText("Quitar del pendrive");
		}
	}
	
	
	//Código extraído de una fuente externa (IA): ------------------
	//Fuente: Claude
	//Código adaptado a los nombres de nuestra clase
	// Vacía las dos columnas y las rellena otra vez con los estados actuales
	private void refrescar() {
		pCentroIzquierda.removeAll();   // quita todas las filas de la columna izquierda
		pCentroDerecha.removeAll();     // y de la derecha
		seleccionado = -1;              // ya no hay ningún documento marcado
		filaSeleccionada = null;
		rellenarColumnas();             // las vuelve a crear leyendo los estados del pendrive
		actualizarBoton();              // el botón vuelve a quedar desactivado

		pCentroIzquierda.revalidate();  // recalcula dónde va cada fila
		pCentroIzquierda.repaint();     // vuelve a dibujar el panel
		pCentroDerecha.revalidate();
		pCentroDerecha.repaint();
	}
	
	
	private void eventos() {
		bAñadirEliminar.addActionListener(e->{
			String doc = nombres[seleccionado];
			if (getEstado(seleccionado) == EstadoDocumento.CONSEGUIDO) {
				setEstado(doc, EstadoDocumento.GUARDADO);
			} else {
				setEstado(doc, EstadoDocumento.CONSEGUIDO);
			}
			refrescar();
		});
	}
	
	
	
	private void configurarVentana() {
		this.setTitle("Pendrive");
		this.setSize(520, 380);
		this.setLocationRelativeTo(null);
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setVisible(true);
	}

	public static void main(String[] args) {
		Partida p = new Partida("Prueba", false, Dificultad.MEDIA); // pon un valor que exista en vuestro enum
		p.getPendrive().actualizarEstado_asesinatos(EstadoDocumento.CONSEGUIDO);
		p.getPendrive().actualizarEstado_corruptos(EstadoDocumento.CONSEGUIDO);
		new JFrameEscritorio(p);
	}
	
}