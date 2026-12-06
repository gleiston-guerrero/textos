// Controlador: interpreta cada opción del usuario y coordina la vista con el modelo
public class ControladorVentas {
	private final ServicioVentas servicio;
	private final VistaConsola vista;

	public ControladorVentas(ServicioVentas servicio, VistaConsola vista) {
		this.servicio = servicio;
		this.vista = vista;
	}

	public void ejecutar() {
		int opcion;
		do {
			opcion = vista.leerOpcion();
			try {
				switch (opcion) {
					case 1 -> registrarProducto();
					case 2 -> vista.mostrarProductos(servicio.listarProductos());
					case 3 -> vender();
					case 4 -> vista.mostrarProductos(
							servicio.listarExistenciasBajas(vista.leerEntero("Umbral: ")));
					case 0 -> vista.mostrarMensaje("Fin de la sesión.");
					default -> vista.mostrarMensaje("Opción no válida.");
				}
			} catch (IllegalArgumentException | IllegalStateException e) {
				// Los casos alternativos se informan sin detener el programa
				vista.mostrarMensaje("No se pudo completar la operación: " + e.getMessage());
			}
		} while (opcion != 0);
	}

	private void registrarProducto() {
		String codigo = vista.leerTexto("Código: ");
		String nombre = vista.leerTexto("Nombre: ");
		double precio = vista.leerReal("Precio: ");
		int existencias = vista.leerEntero("Existencias: ");
		servicio.registrarProducto(new Producto(codigo, nombre, precio, existencias));
		vista.mostrarMensaje("Producto registrado.");
	}

	private void vender() {
		String codigo = vista.leerTexto("Código: ");
		int cantidad = vista.leerEntero("Cantidad: ");
		double subtotal = servicio.registrarVenta(codigo, cantidad);
		vista.mostrarMensaje(String.format("Venta registrada. Subtotal: %.2f", subtotal));
	}
}
