package controlador;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import modelo.NegocioCompra;

public class DataCompra {
	
	private PreparedStatement ps;
	private Conexion cone = new Conexion();
	public boolean cargarCompra(NegocioCompra nc) {
      boolean cargar = false;
      String sql="select * from compras where claveCompra=?";
      try {
    	  Connection con;
    	  con = cone.conectar();
	      ps = con.prepareStatement(sql);
	      ps.setString(1, nc.getClaveCompra());
	      ResultSet rs;
	      rs = ps.executeQuery();
	      if(rs.next()) {
	    	 cargar = true;
	    	 nc.setNombreCompra(rs.getString(2));
	    	 nc.setTalla(rs.getString(3));
	    	 nc.setFecha(rs.getString("fecha"));
	    	 nc.setNumeroUnidades(rs.getString(5));
	    	 nc.setPrecio(rs.getString(6));
	    	 nc.setTotalPagar(rs.getString("totalpagar"));
	    	 InputStream foto = rs.getBinaryStream(8);
	    	 nc.setFoto(foto);
	      }else {
	    	  JOptionPane.showMessageDialog(null, "No existe este registro");
	      }
	      rs.close();
	      ps.close();
	      con.close();
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		//e.printStackTrace();
		JOptionPane.showMessageDialog(null, "Error al consultar" +e);
		
	}
      return cargar;
      
	}
  
	public boolean insertarCompra(NegocioCompra nc) {
		boolean insertar = false;
		String sql = "insert into compras values(?, ?, ?, ?, ?, ?, ?,?)";
		Connection con;
		try {
  	    con = cone.conectar();
	    	ps = con.prepareStatement(sql);
			ps.setString(1, nc.getClaveCompra());
			ps.setString(2, nc.getNombreCompra());
			ps.setString(3, nc.getTalla());
			ps.setString(4, nc.getFecha());
			ps.setString(5, nc.getNumeroUnidades());
			ps.setString(6, nc.getPrecio());
			ps.setString(7, nc.getTotalPagar());
			ps.setBlob(8,nc.getFoto());
			int guardado = ps.executeUpdate();
			if(guardado >0) {
				insertar = true;
				JOptionPane.showMessageDialog(null, "Guardado");
			}else {
				JOptionPane.showMessageDialog(null, "No guardado");
			}
			ps.close();
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			JOptionPane.showMessageDialog(null, "Error al guardar");

		}
		return insertar;
		
		
	}
	public ArrayList<NegocioCompra> cargarCompras(String s){
		
		 ArrayList<NegocioCompra> compras = new  ArrayList<NegocioCompra>();
		 String  sql = "select*from compras where nombrecompra like ? or talla like ?";
		 try {
			 Connection con;
			 con=
			 
		 }
		
		 
		 
		 
		 return compras;
		
		 
		 
	}
	
}
