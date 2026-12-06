import java.util.List;
import java.util.Scanner;

// Vista: única clase que lee del teclado y escribe en pantalla
public class VistaConsola {
	private final Scanner entrada;

	public VistaConsola(Scanner entrada) {
		this.entrada = entrada;
	}

	public int leerOpcion() {
		System.out.println("1. Registrar  2. Listar  3. Vender  4. Existencias bajas  0. Salir");
		return leerEntero("Opción: ");
	}

	public String leerTexto(String mensaje) {
		System.out.print(mensaje);
		return entrada.nextLine().trim();
	}

	public int leerEntero(String mensaje) {
		while (true) {
			try {
				return Integer.parseInt(leerTexto(mensaje));
			} catch (NumberFormatException e) {
				System.out.println("Ingrese un número entero.");
			}
		}
	}

	public double leerReal(String mensaje) {
		while (true) {
			try {
				return Double.parseDouble(leerTexto(mensaje));
			} catch (NumberFormatException e) {
				System.out.println("Ingrese un número real con punto decimal.");
			}
		}
	}

	public void mostrarProductos(List<Producto> productos) {
		for (Producto p : productos) {
			System.out.printf("%-8s %-24s %10.2f %6d%n", p.getCodigo(),
					p.getNombre(), p.getPrecio(), p.getExistencias());
		}
	}

	public void mostrarMensaje(String mensaje) {
		System.out.println(mensaje);
	}
}
