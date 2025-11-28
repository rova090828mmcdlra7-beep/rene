package modelo;

import java.io.InputStream;

public class NegocioCompra {
	
	private String claveCompra;
	private String nombreCompra;
	private String talla;
	private String fecha;
	private String numeroUnidades;
	private String precio;
	private String totalPagar;
	private InputStream foto;
	public InputStream getFoto() {
		return foto;
	}
	public void setFoto(InputStream foto) {
		this.foto = foto;
	}
	public String getClaveCompra() {
		return claveCompra;
	}
	public void setClaveCompra(String claveCompra) {
		this.claveCompra = claveCompra;
	}
	public String getNombreCompra() {
		return nombreCompra;
	}
	public void setNombreCompra(String nombreCompra) {
		this.nombreCompra = nombreCompra;
	}
	public String getTalla() {
		return talla;
	}
	public void setTalla(String talla) {
		this.talla = talla;
	}
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public String getNumeroUnidades() {
		return numeroUnidades;
	}
	public void setNumeroUnidades(String numeroUnidades) {
		this.numeroUnidades = numeroUnidades;
	}
	public String getPrecio() {
		return precio;
	}
	public void setPrecio(String precio) {
		this.precio = precio;
	}
	public String getTotalPagar() {
		return totalPagar;
	}
	public void setTotalPagar(String totalPagar) {
		this.totalPagar = totalPagar;
	}
	public NegocioCompra(String claveCompra, String nombreCompra, String talla, String fecha, String numeroUnidades,
			String precio, String totalPagar, InputStream foto) {
		super();
		this.claveCompra = claveCompra;
		this.nombreCompra = nombreCompra;
		this.talla = talla;
		this.fecha = fecha;
		this.numeroUnidades = numeroUnidades;
		this.precio = precio;
		this.totalPagar = totalPagar;
		this.foto = foto;
	}
	public NegocioCompra() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
