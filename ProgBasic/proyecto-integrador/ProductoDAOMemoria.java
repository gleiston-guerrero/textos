import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Implementación en memoria del mismo contrato, útil para probar la lógica sin base de datos
public class ProductoDAOMemoria implements ProductoDAO {
	private final Map<String, Producto> productos = new TreeMap<>();
	private int ventasRegistradas = 0;

	@Override
	public Producto buscar(String codigo) {
		return productos.get(codigo);
	}

	@Override
	public List<Producto> listar() {
		return new ArrayList<>(productos.values());
	}

	@Override
	public void insertar(Producto producto) {
		productos.put(producto.getCodigo(), producto);
	}

	@Override
	public void registrarVenta(Producto producto, int cantidad, double subtotal) {
		productos.put(producto.getCodigo(), producto);
		ventasRegistradas++;
	}

	public int getVentasRegistradas() {
		return ventasRegistradas;
	}
}
