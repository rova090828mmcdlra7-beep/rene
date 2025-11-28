import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import controlador.Conexion;
import controlador.DataCompra;
import modelo.NegocioCompra;

class TestDataCompra { // Corrección: Cambiado a TestDataCompra (convención de mayúsculas)

	@Test
	void testCargarCompraExito() {
		DataCompra dc = new DataCompra();
		// Asumiendo que "1" es un ID de compra que EXISTE en la base de datos de prueba
		boolean esperado = true;
		NegocioCompra nc = new NegocioCompra();
		nc.setClaveCompra("1");
		boolean real = dc.cargarCompra(nc);
		assertEquals(esperado, real, "La carga de una compra existente debería retornar true.");
	}

	@Test
	void testCargarCompraError() {
		DataCompra dc = new DataCompra();
		// Asumiendo que "999" (o cualquier valor que no exista) NO existe en la base de datos
		boolean esperado = false;
		NegocioCompra nc = new NegocioCompra();
		nc.setClaveCompra("999"); // Usar un ID que definitivamente no exista
		boolean real = dc.cargarCompra(nc);
		assertEquals(esperado, real, "La carga de una compra INEXISTENTE debería retornar false.");
	}
	
	@Test
	void testInsertarCompraExito() { // Corrección: Cambiado a testInsertarCompraExito
		DataCompra dc = new DataCompra();
		// Cuando la inserción es exitosa, se espera que retorne TRUE (lo común en DAOs)
		// ¡Ojo! Este test necesita un ID que AÚN NO EXISTA para ser una inserción válida
		boolean esperado = true; 
		NegocioCompra nc = new NegocioCompra();
		nc.setClaveCompra("99"); // Asumiendo un ID libre
		nc.setNombreCompra("tenis");
		nc.setTalla("27");
		nc.setFecha("2025-11-25"); // Usar un formato de fecha más estándar si es posible
		nc.setNumeroUnidades("1");
		nc.setPrecio("250.00"); // Usar decimales si la base de datos lo espera
		nc.setTotalPagar("250.00");
		boolean real = dc.insertarCompra(nc);
		assertEquals(esperado, real, "La inserción de una nueva compra debería retornar true.");
	}

	@Test
	void testInsertarCompraErrorClaveDuplicada() { // Corrección: Cambiado a testInsertarCompraErrorClaveDuplicada
		DataCompra dc = new DataCompra();
		// Cuando la inserción falla (ej. por clave duplicada), se espera que retorne FALSE
		boolean esperado = false;
		NegocioCompra nc = new NegocioCompra();
		nc.setClaveCompra("1"); // Usar un ID que YA EXISTE para forzar un error de inserción
		nc.setNombreCompra("pelota");
		nc.setTalla("grande");
		nc.setFecha("2025-11-25");
		nc.setNumeroUnidades("2");
		nc.setPrecio("100.00");
		nc.setTotalPagar("200.00");
		boolean real = dc.insertarCompra(nc);
		assertEquals(esperado, real, "La inserción con clave duplicada debería retornar false.");
	}
   
	@Test // Corrección: Añadida la anotación @Test
	void testConexion() {
		Conexion con = new Conexion();
		assertNotNull(con.conectar(), "El método conectar() de la clase Conexion no debe retornar null.");
	}
}
