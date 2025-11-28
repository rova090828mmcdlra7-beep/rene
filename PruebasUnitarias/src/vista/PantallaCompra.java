package vista;

import java.awt.EventQueue;
import java.awt.Image;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controlador.DataCompra;
import modelo.NegocioCompra;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFileChooser;

import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.awt.event.ActionEvent;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class PantallaCompra extends JFrame {

	private JPanel contentPane;
	private JTextField txtClavecompra;
	private JTextField txtNombrecompra;
	private JTextField txtfecha;
	private JTextField txtNumeroUnidades;
	private JTextField txtPrecio;
	private JTextField txtTotalapagar;
	private JTextField txtTalla;
	private String ruta;
	private JLabel lblfoto;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PantallaCompra frame = new PantallaCompra();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public PantallaCompra() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 923, 460);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblClavecompra = new JLabel("Clave compra:");
		lblClavecompra.setBounds(29, 35, 89, 14);
		contentPane.add(lblClavecompra);
		
		txtClavecompra = new JTextField();
		txtClavecompra.setBounds(158, 32, 86, 20);
		contentPane.add(txtClavecompra);
		txtClavecompra.setColumns(10);
		
		JLabel lblNombrecompra = new JLabel("Nombre compra:");
		lblNombrecompra.setBounds(29, 66, 89, 14);
		contentPane.add(lblNombrecompra);
		
		txtNombrecompra = new JTextField();
		txtNombrecompra.setColumns(10);
		txtNombrecompra.setBounds(158, 63, 86, 20);
		contentPane.add(txtNombrecompra);
		
		JLabel lblTalla = new JLabel("Talla:");
		lblTalla.setBounds(29, 101, 65, 14);
		contentPane.add(lblTalla);
		
		JLabel lblFecha = new JLabel("Fecha:");
		lblFecha.setBounds(29, 138, 65, 14);
		contentPane.add(lblFecha);
		
		txtfecha = new JTextField();
		txtfecha.setColumns(10);
		txtfecha.setBounds(158, 135, 86, 20);
		contentPane.add(txtfecha);
		
		JLabel lblNumeroDeUnidades = new JLabel("Numero de Unidades:");
		lblNumeroDeUnidades.setBounds(29, 173, 119, 14);
		contentPane.add(lblNumeroDeUnidades);
		
		txtNumeroUnidades = new JTextField();
		txtNumeroUnidades.setColumns(10);
		txtNumeroUnidades.setBounds(158, 166, 86, 20);
		contentPane.add(txtNumeroUnidades);
		
		JLabel lblPrecio = new JLabel("Precio:");
		lblPrecio.setBounds(29, 201, 65, 14);
		contentPane.add(lblPrecio);
		
		txtPrecio = new JTextField();
		txtPrecio.setColumns(10);
		txtPrecio.setBounds(158, 197, 86, 20);
		contentPane.add(txtPrecio);
		
		JLabel lblTotalAPagar = new JLabel("Total a pagar:");
		lblTotalAPagar.setBounds(29, 229, 89, 14);
		contentPane.add(lblTotalAPagar);
		
		txtTotalapagar = new JTextField();
		txtTotalapagar.setColumns(10);
		txtTotalapagar.setBounds(158, 228, 86, 20);
		contentPane.add(txtTotalapagar);
		
		JButton btnConsultar = new JButton("Consultar");
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				consultar();
			}
		});
		btnConsultar.setBounds(29, 294, 89, 23);
		contentPane.add(btnConsultar);
		
		txtTalla = new JTextField();
		txtTalla.setBounds(158, 94, 86, 20);
		contentPane.add(txtTalla);
		txtTalla.setColumns(10);
		
		JButton btnInsertar = new JButton("Insertar");
		btnInsertar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				insertar();
			}
		});
		btnInsertar.setBounds(155, 294, 89, 23);
		contentPane.add(btnInsertar);
		
	    lblfoto = new JLabel("");
		lblfoto.setBounds(273, 35, 178, 126);
		contentPane.add(lblfoto);
		
		JButton btnFoto = new JButton("Cargar foto");
		btnFoto.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cargarFoto();
			}
		});
		btnFoto.setBounds(292, 197, 137, 23);
		contentPane.add(btnFoto);
		
		JLabel lblBuscar = new JLabel("");
		lblBuscar.setBounds(639, 201, 159, 14);
		contentPane.add(lblBuscar);
		
		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.setBounds(808, 197, 89, 23);
		contentPane.add(btnBuscar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(285, 255, 612, 166);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null, "", null, null},
				{null, null, null, null, null, null, null},
				{null, null, null, null, null, null, null},
			},
			new String[] {
				"Clave Compra", "Nombre Compra", "Talla", "Fecha", "Unidades", "Precio", "Total a Pagar"
			}
		));
		table.getColumnModel().getColumn(0).setPreferredWidth(80);
		table.getColumnModel().getColumn(0).setMinWidth(19);
		table.getColumnModel().getColumn(0).setMaxWidth(89);
		table.getColumnModel().getColumn(1).setPreferredWidth(96);
		scrollPane.setViewportView(table);
	}
	
	private boolean consultar() {
		DataCompra dc = new DataCompra();
		NegocioCompra nc = new NegocioCompra();
		nc.setClaveCompra(txtClavecompra.getText());
		boolean consultado = dc.cargarCompra(nc);
		txtNombrecompra.setText(nc.getNombreCompra());
		txtTalla.setText(nc.getTalla());
		txtfecha.setText(nc.getFecha());
		txtNumeroUnidades.setText(nc.getNumeroUnidades());
		txtPrecio.setText(nc.getPrecio());
		txtTotalapagar.setText(nc.getTotalPagar());
		try {
			BufferedImage fot = ImageIO.read(nc.getFoto());
			ImageIcon fic = new ImageIcon(fot.getScaledInstance(lblfoto.getWidth(), lblfoto.getHeight(), 0));
			lblfoto.setIcon(fic);
		} catch (IOException e) {
			JOptionPane.showMessageDialog(null, "Error al mostrar la foto"+e);
		}
		return consultado;
		
	}
	
	private boolean insertar() {
		DataCompra dc = new DataCompra();
		NegocioCompra nc = new NegocioCompra();
		nc.setClaveCompra(txtClavecompra.getText());
		nc.setNombreCompra(txtNombrecompra.getText());
		nc.setTalla(txtTalla.getText());
		nc.setFecha(txtfecha.getText());
		nc.setNumeroUnidades(txtNumeroUnidades.getText());
		nc.setPrecio(txtPrecio.getText());
		nc.setTotalPagar(txtTotalapagar.getText());
		try {
			FileInputStream fis = new FileInputStream(new File(ruta));
			nc.setFoto(fis);
		} catch (FileNotFoundException e) {
			JOptionPane.showMessageDialog(null, "Error al guardar la foto"+e);
		}
		
		return dc.insertarCompra(nc);
	}
	private void cargarFoto(){
	JFileChooser fc = new 	JFileChooser();
	int seleccion = fc.showOpenDialog(null);
	if(seleccion ==fc.APPROVE_OPTION) {
		File foto = fc.getSelectedFile();
		ruta = foto.getAbsolutePath();
		Image fic = new ImageIcon(ruta).getImage();
		ImageIcon foic = new ImageIcon(fic.getScaledInstance(lblfoto.getWidth(), lblfoto.getHeight(),0));
		lblfoto.setIcon(foic);
	}
	}
	}
