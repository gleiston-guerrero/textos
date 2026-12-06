import java.util.List;

// Contrato de acceso a datos: el resto del sistema no sabe dónde se guardan los productos
public interface ProductoDAO {
	Producto buscar(String codigo);
	List<Producto> listar();
	void insertar(Producto producto);
	void registrarVenta(Producto producto, int cantidad, double subtotal);
}
