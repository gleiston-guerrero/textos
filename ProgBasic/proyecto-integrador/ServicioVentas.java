import java.util.ArrayList;
import java.util.List;

// Modelo: reglas de negocio del inventario, independientes de la vista y del almacenamiento
public class ServicioVentas {
	private final ProductoDAO dao;

	public ServicioVentas(ProductoDAO dao) {
		this.dao = dao;
	}

	public void registrarProducto(Producto producto) {
		if (dao.buscar(producto.getCodigo()) != null) {
			throw new IllegalArgumentException("Código duplicado: " + producto.getCodigo() + ".");
		}
		dao.insertar(producto);
	}

	public List<Producto> listarProductos() {
		return dao.listar();
	}

	// Productos cuyas existencias son menores que el umbral indicado
	public List<Producto> listarExistenciasBajas(int umbral) {
		List<Producto> resultado = new ArrayList<>();
		for (Producto p : dao.listar()) {
			if (p.getExistencias() < umbral) {
				resultado.add(p);
			}
		}
		return resultado;
	}

	public double registrarVenta(String codigo, int cantidad) {
		Producto producto = dao.buscar(codigo);
		if (producto == null) {
			throw new IllegalArgumentException("Producto inexistente: " + codigo + ".");
		}
		producto.descontar(cantidad);              // valida la regla antes de persistir
		double subtotal = producto.getPrecio() * cantidad;
		dao.registrarVenta(producto, cantidad, subtotal);
		return subtotal;
	}
}
