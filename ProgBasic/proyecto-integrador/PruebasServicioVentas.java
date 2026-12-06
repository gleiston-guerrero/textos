// Pruebas de las reglas de negocio con el DAO en memoria: no requieren base de datos
public class PruebasServicioVentas {
	private static int fallos = 0;

	private static void verificar(boolean condicion, String caso) {
		System.out.println((condicion ? "[OK]    " : "[FALLA] ") + caso);
		if (!condicion) {
			fallos++;
		}
	}

	public static void main(String[] args) {
		ProductoDAOMemoria dao = new ProductoDAOMemoria();
		ServicioVentas servicio = new ServicioVentas(dao);
		servicio.registrarProducto(new Producto("P01", "Cuaderno", 2.50, 10));

		// CP-01: venta válida descuenta existencias, calcula el subtotal y se persiste
		double subtotal = servicio.registrarVenta("P01", 4);
		verificar(subtotal == 10.0 && dao.buscar("P01").getExistencias() == 6
				&& dao.getVentasRegistradas() == 1, "CP-01 venta válida");

		// CP-02: venta mayor que las existencias se rechaza sin modificar el inventario
		try {
			servicio.registrarVenta("P01", 7);
			verificar(false, "CP-02 existencias insuficientes");
		} catch (IllegalStateException e) {
			verificar(dao.buscar("P01").getExistencias() == 6
					&& dao.getVentasRegistradas() == 1, "CP-02 existencias insuficientes");
		}

		// CP-03: producto inexistente
		try {
			servicio.registrarVenta("X99", 1);
			verificar(false, "CP-03 producto inexistente");
		} catch (IllegalArgumentException e) {
			verificar(true, "CP-03 producto inexistente");
		}

		// CP-04: cantidad cero o negativa
		try {
			servicio.registrarVenta("P01", 0);
			verificar(false, "CP-04 cantidad no positiva");
		} catch (IllegalStateException e) {
			verificar(true, "CP-04 cantidad no positiva");
		}

		// CP-05: código duplicado
		try {
			servicio.registrarProducto(new Producto("P01", "Otro", 1.0, 1));
			verificar(false, "CP-05 código duplicado");
		} catch (IllegalArgumentException e) {
			verificar(true, "CP-05 código duplicado");
		}

		// CP-06: existencias bajas (P01 tiene 6 unidades; P02, 50)
		servicio.registrarProducto(new Producto("P02", "Lápiz", 0.40, 50));
		verificar(servicio.listarExistenciasBajas(10).size() == 1
				&& servicio.listarExistenciasBajas(10).get(0).getCodigo().equals("P01"),
				"CP-06 existencias bajas");

		System.out.println("Casos fallidos: " + fallos);
	}
}
