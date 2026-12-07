package es.deusto.ingenieria.proyecto.scape_room.gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.Window;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Flow;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JTree;
import javax.swing.SwingUtilities;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;
import javax.swing.tree.TreePath;

import es.deusto.ingenieria.proyecto.scape_room.domain.Dificultad;
import es.deusto.ingenieria.proyecto.scape_room.domain.Partida;

public class JFrameExploradorArchivos extends JFrame {

	private static final long serialVersionUID = 1L;
	
	private List<String> nombreFotosChat = Arrays.asList("9.png", "M.png", "G.png");
	
	private Partida partida;
	
	private JPanel pIzquierda;
	private JPanel pCentro;
	private JPanel pSuperior;
	private JPanel pBoton;
	private JPanel pBarraBusqueda;
	private JTree jTreeArchivos;
	private MouseAdapter dobleClickNodo;
	
	private int dimensionImagenPeque = 25;
	private int dimensionImagenGrande = 40;
	
	private JButton btnSuperior;
	private JTextField barraBusqueda;
	private JTextField txtRuta;
	
	private Map<String, List<String>> mapaTree;
	
	private ImageIcon flechaArriba = new ImageIcon("images/explorador_archivos/flecha-hacia-arriba.png");

	public JFrameExploradorArchivos(Partida partida) {
		this.partida = partida;
		
		this.setTitle("Explorador de archivos");
		this.setLayout( new BorderLayout() );
		this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		this.setSize( new Dimension(900,700) );
		this.setLocationRelativeTo(null);
		this.setResizable(true);
		
		pIzquierda = new JPanel(new BorderLayout());
		this.add(pIzquierda, BorderLayout.WEST);
		
		pCentro = new JPanel(new BorderLayout());
		pCentro.setPreferredSize(new Dimension(650,600));
		pCentro.setBackground(Color.WHITE);
		this.add(pCentro, BorderLayout.CENTER);
		
		crearPanelSuperior();
		
		mapaTree = crearMapaArchivos();
		
		jTreeArchivos = crearTreeExplorador(mapaTree);
		dobleClickNodo = dobleClick(jTreeArchivos,pCentro);
		jTreeArchivos.addMouseListener(dobleClickNodo);
		JScrollPane scrollPane = new JScrollPane(jTreeArchivos);
		scrollPane.setPreferredSize(new Dimension(250,600));
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		pIzquierda.add(scrollPane,BorderLayout.CENTER);
		
		this.setVisible(true);
	}
	
	private void crearPanelSuperior() {
		pSuperior = new JPanel( new BorderLayout() );
		pSuperior.setBackground(new Color(220, 220, 220));
		
		// Boton para acceder a carpeta superior
		btnSuperior = new JButton();
		Image imagenFlechaEscalada = flechaArriba.getImage().getScaledInstance(20,20,Image.SCALE_SMOOTH);
		btnSuperior.setIcon( new ImageIcon(imagenFlechaEscalada) );
		btnSuperior.setPreferredSize( new Dimension(20,20) );
		btnSuperior.setContentAreaFilled(false);
		btnSuperior.setBorderPainted(false);
		btnSuperior.setBorder(null);
		btnSuperior.setOpaque(false);
		btnSuperior.setFocusPainted(false);
		btnSuperior.addActionListener( e -> subirDeNivel(jTreeArchivos,pCentro));
		pBoton = new JPanel( new FlowLayout(FlowLayout.LEFT) );
		pBoton.add(btnSuperior);
		pBoton.setBorder( BorderFactory.createEmptyBorder(10, 20, 0, 20));
		pBoton.setOpaque(false);
		
		// Barra busqueda
		pBarraBusqueda = new JPanel( new FlowLayout(FlowLayout.RIGHT) );
		pBarraBusqueda.setOpaque(false);
		barraBusqueda = new JTextField();
		barraBusqueda.setPreferredSize( new Dimension( 200, 30) );
		barraBusqueda.addActionListener( e -> buscarArchivo() );
		barraBusqueda.setFont(new Font("Arial", Font.BOLD, 16));
		pBarraBusqueda.setBorder( BorderFactory.createEmptyBorder(10, 0, 0, 20));
		pBarraBusqueda.add(barraBusqueda);
		
		// Ruta de los archivos en el sistema
		txtRuta = new JTextField("Este equipo");
		txtRuta.setEditable(false);
		txtRuta.setFont(new Font("Arial", Font.BOLD, 16));
		txtRuta.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(new Color(180, 180, 180)),
				BorderFactory.createEmptyBorder(0, 10, 0, 10)));
		
		// Añadir elementos a panel y al JFrame
		pSuperior.add(pBoton, BorderLayout.WEST);
		pSuperior.add(pBarraBusqueda, BorderLayout.EAST);
		pSuperior.add(txtRuta, BorderLayout.CENTER);
		this.add(pSuperior, BorderLayout.NORTH);
	}
	
	private JTree crearTreeExplorador(Map<String,List<String>> mapaTree) {
		DefaultMutableTreeNode rootNode = new DefaultMutableTreeNode("Este equipo");
		DefaultMutableTreeNode carpetaNode;
		for ( String carpeta: mapaTree.keySet() ) {
			carpetaNode = new DefaultMutableTreeNode(carpeta);
			rootNode.add(carpetaNode);
			for ( String subcarpeta: mapaTree.get(carpeta) ) {
				carpetaNode.add(new DefaultMutableTreeNode(subcarpeta));
			}
		}
		JTree treeArchivos = new JTree(rootNode);
		treeArchivos.setRowHeight(40);
		DefaultTreeCellRenderer rendererTree = new DefaultTreeCellRenderer() {
			@Override
			public Component getTreeCellRendererComponent(JTree tree, Object value, boolean sel, boolean expanded,
					boolean leaf, int row, boolean hasFocus) {
				super.getTreeCellRendererComponent(tree, value, sel, expanded, leaf, row, hasFocus);
				if ( value instanceof DefaultMutableTreeNode ) {
					DefaultMutableTreeNode node = (DefaultMutableTreeNode) value;
					String nombreNodo = (String) node.getUserObject();
					this.setFont( new Font("Arial", Font.BOLD, 14) );
					if ( nombreNodo.equals("Este equipo") ) {
						this.setIcon(imagenEscalada("images/explorador_archivos/escritorio.png",dimensionImagenPeque));
					} else if ( nombreNodo.equals("Documentos") ) {
						this.setIcon(imagenEscalada("images/explorador_archivos/carpeta.png",dimensionImagenPeque));
					} else if ( nombreNodo.equals("Escritorio") ) {
						this.setIcon(imagenEscalada("images/explorador_archivos/escritorio (1).png",dimensionImagenPeque));
					} else if ( nombreNodo.equals("Papelera") ) {
						this.setIcon(imagenEscalada("images/explorador_archivos/papelera-de-reciclaje.png",dimensionImagenPeque));
					} else if ( nombreNodo.equals("Imágenes") ) {
						this.setIcon(imagenEscalada("images/explorador_archivos/imagen.png",dimensionImagenPeque));
					} else if ( nombreNodo.contains("Doc") ) {
						this.setIcon(imagenEscalada("images/explorador_archivos/google-docs.png",dimensionImagenPeque));
					} else if ( nombreNodo.toLowerCase().contains("borrado") ) {
						this.setIcon(imagenEscalada("images/explorador_archivos/borrar.png",dimensionImagenPeque));
					} else if ( nombreNodo.toLowerCase().contains(".png") ) {
						this.setIcon(imagenEscalada("images/explorador_archivos/imagen.png",dimensionImagenPeque));
					} else if ( nombreNodo.equals("Chat") ) {
						this.setIcon(imagenEscalada("images/escritorio/chat.png",dimensionImagenPeque));
					} else if ( nombreNodo.equals("Terminal") ) {
						this.setIcon(imagenEscalada("images/escritorio/terminal.png",dimensionImagenPeque));
					} else if ( nombreNodo.equals("familia_fjerda.jpg") ) {
						this.setIcon(imagenEscalada("images/explorador_archivos/borrar.png",dimensionImagenPeque));
					} else if ( nombreNodo.equals("Facturas") | nombreNodo.equals("Asesinatos") ) {
						this.setIcon(imagenEscalada("images/explorador_archivos/carpeta.png",dimensionImagenPeque));
					} else if ( nombreNodo.equals("Armas SIS") ) {
						this.setIcon(imagenEscalada("images/explorador_archivos/sobresalir.png",dimensionImagenPeque));
					}
					else {
						this.setIcon(imagenEscalada("images/explorador_archivos/expediente.png",dimensionImagenPeque));
					}
				}
				return this;
			}
		};
		treeArchivos.setCellRenderer(rendererTree);
		return treeArchivos;
	}
	
	private ImageIcon imagenEscalada(String path, int tamano) {
		ImageIcon imagenEscalada = new ImageIcon(path);
		return imagenEscalada = new ImageIcon(imagenEscalada.getImage().getScaledInstance(tamano, tamano, Image.SCALE_DEFAULT));
	}
	
	public static Map<String,List<String>> crearMapaArchivos() {
		Map<String, List<String>> mapaTree = new HashMap<String, List<String>>();
		mapaTree.put("Escritorio", Arrays.asList("Papelera","Chat","Terminal"));
		mapaTree.put("Documentos", Arrays.asList("Doc1","Doc2","Doc3","Doc4"));
		mapaTree.put("Imágenes", Arrays.asList("9.png","G.png","M.png"));
		mapaTree.put("Papelera", Arrays.asList("familia_fjerda.jpg"));
		mapaTree.put("Facturas", Arrays.asList());
		mapaTree.put("Asesinatos", Arrays.asList());
		return mapaTree;
	}
	
	private void subirDeNivel(JTree tree,JPanel panel) {
		// código generado con ayuda de IA
		TreePath rutaNodoSeleccionado = tree.getSelectionPath(); // cogemos la ruta del nodo actualmente seleccionado
		if ( rutaNodoSeleccionado != null ) {
			DefaultMutableTreeNode nodoActual = (DefaultMutableTreeNode) rutaNodoSeleccionado.getLastPathComponent(); // cogemos nodo actual
			DefaultMutableTreeNode nodoParent = (DefaultMutableTreeNode) nodoActual.getParent(); // cogemos parent del nodo actual
			if ( nodoParent != null ) { // si el nodo parent no es null significa que no estamos en el valor "este equipo",podemos usar el boton correctamente
				TreePath rutaNodoParent = new TreePath(nodoParent.getPath()); // cogemos ruta del nodo parent
				tree.setSelectionPath(rutaNodoParent); // sustituimos la seleccion anterior por la seleccion nueva del parent
				tree.scrollPathToVisible(rutaNodoParent); // visualizamos el cambio
				String nombre = (String) nodoParent.getUserObject();
				if ( nodoParent != null ) {
					if ( !nodoParent.isLeaf() || nombre.equals("Facturas") || nombre.equals("Asesinatos") ) {
						generarPaneles(nombre, panel);
					}
				}
			}
		}
	}
	
	private MouseAdapter dobleClick(JTree tree,JPanel panel) {
		MouseAdapter click = new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				TreePath rutaNodoSelec = tree.getPathForLocation(e.getX(), e.getY());
				DefaultMutableTreeNode nodoSelec = (DefaultMutableTreeNode) rutaNodoSelec.getLastPathComponent();
				String nombreArchivo = nodoSelec.getUserObject().toString();
				if ( e.getClickCount() == 1 ) {
					if ( rutaNodoSelec != null ) {
						if ( !nodoSelec.isLeaf() ) {
							generarPaneles(nombreArchivo, panel);
						} else {
							if ( nombreArchivo.equals("Terminal") ) {
								int respuesta = JOptionPane.showConfirmDialog(
					                    panel, "¿Deseas abrir la Terminal?","Abrir elemento",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
					                if (respuesta == JOptionPane.YES_OPTION) {
					                    new JFrameTerminal();
					                }
							} else if ( nombreArchivo.equals("Chat") ) {
								int respuesta = JOptionPane.showConfirmDialog(
					                    panel, "¿Deseas abrir el Chat?","Abrir elemento",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
					                if (respuesta == JOptionPane.YES_OPTION) {
					                    new JFrameChat();
					                }
							} else if ( nombreArchivo.equals("Papelera") ) {
								int respuesta = JOptionPane.showConfirmDialog(
					                    panel, "¿Deseas abrir la Papelera?","Abrir elemento",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
					                if (respuesta == JOptionPane.YES_OPTION) {
					                    new JFramePapelera();
					                }
							} else if ( nombreArchivo.equals("Facturas") ) {
								generarPaneles("Facturas", panel);
							} else if ( nombreArchivo.equals("Asesinatos") ) {
								JPasswordField contrasena = new JPasswordField();
								contrasena.setPreferredSize(new Dimension(200,30));
								JLabel labelContra = new JLabel("Contraseña:");
								JPanel panelContra = new JPanel();
								panelContra.add(labelContra);
								panelContra.add(contrasena);
								panelContra.setPreferredSize(new Dimension(300,50));
								while ( true ) {
									int respuesta = JOptionPane.showConfirmDialog(
					                        panel, panelContra, "Acceso ENCRIPTADO",
					                        JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
									if ( respuesta != JOptionPane.OK_OPTION ) {
										JPanel nuevoPanel = new JPanel();
										nuevoPanel.setLayout(new BorderLayout());
										panel.removeAll();
										panel.add(nuevoPanel, BorderLayout.CENTER);
										panel.revalidate();
										panel.repaint();
										return;
									}
					            	String contraIntroducida = String.valueOf(contrasena.getPassword());
					                if ( contraIntroducida.equals("paro") ) {
					                	JPanel nuevoPanel = crearPanelAsesinatos();
										panel.removeAll();
										panel.add(nuevoPanel, BorderLayout.CENTER);
										panel.revalidate();
										panel.repaint();
										seleccionarNodoEnTree("Asesinatos");
										return;
					                } else {
					                	JOptionPane.showMessageDialog(panel,"Contraseña incorrecta. Inténtalo de nuevo.","Error",JOptionPane.ERROR_MESSAGE);
					                }
								}
							} else if ( nombreArchivo.contains(".png") ) {
								String ruta = "images/fotos_pistas_chat/"+nombreArchivo;
								System.out.println(ruta);
								new JFrameVisualizarImagenes(ruta, panel);
							}
						}
					}
				}
			}
		};
		return click;
	}
	
	private JPanel crearPanelCentralEsteEquipo() {
		JPanel panel = new JPanel( new GridLayout(2,1) );
		
		JPanel panelArriba = new JPanel( new BorderLayout() );
		panelArriba.setOpaque(false);
		JPanel panelElementos = new JPanel( new GridLayout(2,2) );
		panelElementos.setOpaque(false);
		JLabel labelTitulo = new JLabel("Acceso rápido");
		panelArriba.add(labelTitulo,BorderLayout.NORTH);
		
		JButton btnEscritorio = new JButton("Escritorio");
		establecerIcono(btnEscritorio, true);
		settingsBtn(btnEscritorio);
		btnEscritorio.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				int respuesta = JOptionPane.showConfirmDialog(
	                    panel, "¿Deseas volver al Escritorio?","Abrir elemento",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
	                if (respuesta == JOptionPane.YES_OPTION) {
	                	Window ventana = SwingUtilities.getWindowAncestor(btnEscritorio);
	                    if (ventana != null) {
	                        ventana.dispose();
	                    }
	                }
			}
		});
		
		JButton btnDocumentos = new JButton("Documentos");
		establecerIcono(btnDocumentos, true);
		settingsBtn(btnDocumentos);
		btnDocumentos.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				generarPaneles("Documentos", pCentro);
			}
		});
		
		JButton btnImagenes = new JButton("Imágenes");
		establecerIcono(btnImagenes, true);
		settingsBtn(btnImagenes);
		btnImagenes.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				generarPaneles("Imágenes", pCentro);
			}
		});
		
		JButton btnPapelera = new JButton("Papelera");
		establecerIcono(btnPapelera, true);
		settingsBtn(btnPapelera);
		btnPapelera.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				generarPaneles("Papelera", pCentro);
			}
		});
		
		panelElementos.add(btnEscritorio);
		panelElementos.add(btnDocumentos);
		panelElementos.add(btnImagenes);
		panelElementos.add(btnPapelera);
		panelArriba.setBorder(BorderFactory.createEmptyBorder(10,30,0,0));
		panelElementos.setBorder(BorderFactory.createEmptyBorder(0,10,0,0));
		panelArriba.add(panelElementos, BorderLayout.CENTER);
		panel.add(panelArriba);

		JPanel panelAbajo = crearPanelArchivos("Archivos recientes");
		panel.add(panelAbajo);
		panel.setBackground(Color.WHITE);
		
		return panel;
	}
	
	private JPanel crearPanelEscritorio() {
		return crearPanelArchivos("Escritorio",mapaTree.get("Escritorio"));
	}
	
	private JPanel crearPanelDocumentos() {
		return crearPanelArchivos("Documentos",mapaTree.get("Documentos"));
	}
	
	private JPanel crearPanelPapelera() {
		return crearPanelArchivos("Papelera",mapaTree.get("Papelera"));
	}
	
	private JPanel crearPanelImagenes() {
		return crearPanelArchivos("Imágenes",mapaTree.get("Imágenes"));
	}
	
	private JPanel crearPanelFacturas() {
		JLabel labelTitulo = new JLabel("Facturas");
		JPanel panel = new JPanel( new BorderLayout() );
		panel.setOpaque(false);
		JPanel panelArchivos = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panelArchivos.setBackground(Color.WHITE);
		
		JButton btnTablaArmas = new JButton();
		btnTablaArmas.setText("Armas SIS");
		btnTablaArmas.setIcon(imagenEscalada("images/explorador_archivos/sobresalir.png",dimensionImagenPeque));
		btnTablaArmas.setContentAreaFilled(false);
		btnTablaArmas.setBorderPainted(false);
		btnTablaArmas.setFocusPainted(false);
		btnTablaArmas.setOpaque(false);
		btnTablaArmas.addMouseListener( new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnTablaArmas.setContentAreaFilled(true);
				btnTablaArmas.setBackground(new Color(215, 232, 250));
				btnTablaArmas.setBorderPainted(true);
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
				btnTablaArmas.setContentAreaFilled(false);
				btnTablaArmas.setBorderPainted(false);
			}
		});
		btnTablaArmas.addActionListener( e -> new JFrameDocArmas() );
		panelArchivos.add(btnTablaArmas);
		
		panel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
		panelArchivos.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
		
		panel.add(labelTitulo, BorderLayout.NORTH);
		panel.add(panelArchivos, BorderLayout.CENTER);
		
		return panel;
	}
	
	private JPanel crearPanelAsesinatos() {
		JLabel labelTitulo = new JLabel("Archivos encriptados");
		JPanel panel = new JPanel( new BorderLayout() );
		panel.setOpaque(false);
		JPanel panelArchivos = new JPanel(new FlowLayout(FlowLayout.LEFT));
		panelArchivos.setBackground(Color.WHITE);
		
		JButton btnTablaAsesinatos = new JButton();
		btnTablaAsesinatos.setText("Encargos SIS");
		btnTablaAsesinatos.setIcon(imagenEscalada("images/explorador_archivos/sobresalir.png",dimensionImagenPeque));
		btnTablaAsesinatos.setContentAreaFilled(false);
		btnTablaAsesinatos.setBorderPainted(false);
		btnTablaAsesinatos.setFocusPainted(false);
		btnTablaAsesinatos.setOpaque(false);
		btnTablaAsesinatos.addMouseListener( new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				btnTablaAsesinatos.setContentAreaFilled(true);
				btnTablaAsesinatos.setBackground(new Color(215, 232, 250));
				btnTablaAsesinatos.setBorderPainted(true);;
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
				btnTablaAsesinatos.setContentAreaFilled(false);
				btnTablaAsesinatos.setBorderPainted(false);
			}
		});
		btnTablaAsesinatos.addActionListener( e -> new JTableAsesinatos() );
		panelArchivos.add(btnTablaAsesinatos);
		
		panel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
		panelArchivos.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
		
		panel.add(labelTitulo, BorderLayout.NORTH);
		panel.add(panelArchivos, BorderLayout.CENTER);
		
		return panel;
	}
	
	private JPanel crearPanelArchivos(String titulo) {
		JLabel labelTitulo = new JLabel(titulo);
		JPanel panel = new JPanel( new BorderLayout() );
		panel.setOpaque(false);
		JPanel panelArchivos = new JPanel();
		panelArchivos.setBackground(Color.WHITE);
		panelArchivos.setLayout(new BoxLayout(panelArchivos, BoxLayout.Y_AXIS));
		for ( String carpeta: this.mapaTree.keySet() ) {
			for ( String archivo: mapaTree.get(carpeta) ) {
				JButton btnArchivo = new JButton(archivo);
				establecerIcono(btnArchivo,false);
				settingsBtn(btnArchivo);
				btnArchivo.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
				panelArchivos.add(btnArchivo);
			}
		}
		JScrollPane scroll = new JScrollPane(panelArchivos);
		scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scroll.setBackground(Color.WHITE);
		panel.add(labelTitulo,BorderLayout.NORTH);
		panel.add(scroll,BorderLayout.CENTER);
		panel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
		scroll.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
		return panel;
	}
	
	private JPanel crearPanelArchivos(String titulo, List<String> archivos) {
		JLabel labelTitulo = new JLabel(titulo);
		JPanel panel = new JPanel( new BorderLayout() );
		panel.setOpaque(false);
		JPanel panelArchivos = new JPanel();
		panelArchivos.setBackground(Color.WHITE);
		panelArchivos.setLayout(new BoxLayout(panelArchivos, BoxLayout.Y_AXIS));
		for ( String archivo: archivos ) {
			JButton btnArchivo = new JButton(archivo);
			establecerIcono(btnArchivo,false);
			settingsBtn(btnArchivo);
			btnArchivo.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
			panelArchivos.add(btnArchivo);
		}
		JScrollPane scroll = new JScrollPane(panelArchivos);
		scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
		scroll.setBackground(Color.WHITE);
		panel.add(labelTitulo,BorderLayout.NORTH);
		panel.add(scroll,BorderLayout.CENTER);
		panel.setBorder(BorderFactory.createEmptyBorder(0, 30, 0, 0));
		scroll.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));
		return panel;
	}
	
	private void establecerIcono( JComponent componente, boolean grande ) {
		String nombre = "";
		ImageIcon icono;
		JLabel label = null;
		JButton boton = null;
		if ( componente instanceof JLabel ) {
			label = (JLabel) componente;
			nombre = label.getText();
		} else if ( componente instanceof JButton ) {
			boton = (JButton) componente;
			nombre = boton.getText(); 
		} else {
			System.err.println("Ha habido un error al establecer el icóno del componente " + componente);
			return;
		}
		
		int tamano;
		if ( grande ) {
			tamano = dimensionImagenGrande;
		} else {
			tamano = dimensionImagenPeque;
		}

		if ( nombre.equals("Este equipo") ) {
			icono = imagenEscalada("images/explorador_archivos/escritorio.png",tamano);
		} else if ( nombre.equals("Documentos") ) {
			icono = imagenEscalada("images/explorador_archivos/carpeta.png",tamano);
		} else if ( nombre.equals("Escritorio") ) {
			icono = imagenEscalada("images/explorador_archivos/escritorio (1).png",tamano);
		} else if ( nombre.equals("Papelera") ) {
			icono = imagenEscalada("images/explorador_archivos/papelera-de-reciclaje.png",tamano);
		} else if ( nombre.equals("Imágenes") ) {
			icono = imagenEscalada("images/explorador_archivos/imagen.png",tamano);
		} else if ( nombre.contains("Doc") ) {
			icono = imagenEscalada("images/explorador_archivos/google-docs.png",tamano);
		} else if ( nombre.toLowerCase().contains("borrado") ) {
			icono = imagenEscalada("images/explorador_archivos/borrar.png",tamano);
		} else if ( nombreFotosChat.contains(nombre) ) {
			icono = imagenEscalada("images/explorador_archivos/imagen.png",tamano);
		} else if ( nombre.equals("Chat") ) {
			icono = imagenEscalada("images/escritorio/chat.png",tamano);
		} else if ( nombre.equals("Terminal") ) {
			icono = imagenEscalada("images/escritorio/terminal.png",tamano);
		} else if ( nombre.equals("familia_fjerda.jpg") ) {
			icono = imagenEscalada("images/explorador_archivos/borrar.png",tamano);
		} else if ( nombre.equals("Facturas") | nombre.equals("Asesinatos") ) {
			icono = imagenEscalada("images/explorador_archivos/carpeta.png",tamano);
		} else if ( nombre.equals("Armas SIS") ) {
			icono = imagenEscalada("images/explorador_archivos/sobresalir.png",tamano);
		} else {
			icono = imagenEscalada("images/explorador_archivos/expediente.png",tamano);
		}
		
		if ( label != null ) {
			label.setIcon(icono);
		} else if ( boton != null ) {
			boton.setIcon(icono);
			boton.setContentAreaFilled(false);
			boton.setBorderPainted(false);
			boton.setFocusPainted(false);
			boton.setOpaque(false);
			boton.setHorizontalAlignment(JLabel.LEFT);
		}
	}
	
	public void settingsBtn (JButton boton) {
		boton.addMouseListener( new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				boton.setContentAreaFilled(true);
				boton.setBackground(new Color(215, 232, 250));
				boton.setBorderPainted(true);;
			}
			
			@Override
			public void mouseExited(MouseEvent e) {
				boton.setContentAreaFilled(false);
				boton.setBorderPainted(false);
			}
		});
	}
	
	public void generarPaneles(String nombre, JPanel panel) {
		JPanel nuevoPanel = null;
		if ( nombre.equals("Este equipo")) {
			nuevoPanel = crearPanelCentralEsteEquipo();
			txtRuta.setText("Este equipo");
		} else if ( nombre.equals("Escritorio")) {
			nuevoPanel = crearPanelEscritorio();
			txtRuta.setText("Este equipo > Escritorio");
		} else if ( nombre.equals("Documentos")) {
			nuevoPanel = crearPanelDocumentos();
			txtRuta.setText("Este equipo > Documentos");
		} else if ( nombre.equals("Papelera")) {
			nuevoPanel = crearPanelPapelera();
			txtRuta.setText("Este equipo > Papelera");
		} else if ( nombre.equals("Imágenes")) {
			nuevoPanel = crearPanelImagenes();
			txtRuta.setText("Este equipo > Imágenes");
		} else if ( nombre.equals("Facturas") ) {
			nuevoPanel = crearPanelFacturas();
			txtRuta.setText("Este equipo > Facturas");
		}
		
		if ( nuevoPanel != null ) {
			panel.removeAll();
			panel.add(nuevoPanel, BorderLayout.CENTER);
			panel.revalidate();
			panel.repaint();
			
			seleccionarNodoEnTree(nombre);
		}
	}
	
	public void buscarArchivo() {
		String textoBuscado = barraBusqueda.getText().trim();
		if ( textoBuscado.isEmpty() ) {
			return;
		}
		
		if ( textoBuscado.equalsIgnoreCase("Este equipo") ) {
			generarPaneles("Este equipo", pCentro);
			return;
		}
		
		for ( String carpeta: mapaTree.keySet() ) {
			if ( carpeta.equalsIgnoreCase(textoBuscado) ) {
				generarPaneles(carpeta, pCentro);
				return;
			} else {
				for ( String archivo: mapaTree.get(carpeta) ) {
					if ( archivo.equalsIgnoreCase(textoBuscado) ) {
						generarPaneles(carpeta, pCentro);
						return;
					}
				}
			}
		}
		JOptionPane.showMessageDialog(this,
				"No se encontró ningún elemento llamado " + textoBuscado,
				"Búsqueda sin resultados",
				JOptionPane.INFORMATION_MESSAGE);
	}
	
	// código generado con IA
	private void seleccionarNodoEnTree(String nombreNodo) {
		DefaultMutableTreeNode root = (DefaultMutableTreeNode) jTreeArchivos.getModel().getRoot();
		if ( root.getUserObject().toString().equals(nombreNodo) ) {
			TreePath path = new TreePath(root.getPath());
			jTreeArchivos.setSelectionPath(path);
			jTreeArchivos.scrollPathToVisible(path);
			return;
		}
		for ( int i = 0; i < root.getChildCount(); i++ ) {
			DefaultMutableTreeNode carpeta = (DefaultMutableTreeNode) root.getChildAt(i);
			if ( carpeta.getUserObject().toString().equals(nombreNodo) ) {
				TreePath path = new TreePath(carpeta.getPath());
				jTreeArchivos.setSelectionPath(path);
				jTreeArchivos.scrollPathToVisible(path);
				return;
			}
		}
	}
	
	public static void main(String[] args) {
		Partida partida = new Partida("jugador random", true, Dificultad.FACIL);
		JFrameExploradorArchivos exploradorArchivos = new JFrameExploradorArchivos(partida);
	}

}
