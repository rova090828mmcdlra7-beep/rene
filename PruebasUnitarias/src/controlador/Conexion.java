package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.swing.JOptionPane;

public class Conexion {
	
	private Connection con;
	
	public  Connection conectar() {
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/tiendadeportiva","root","");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Error al conectar:" +e);
		}
		return con;
		
	}

}
