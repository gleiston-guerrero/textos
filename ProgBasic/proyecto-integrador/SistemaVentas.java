import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

// Punto de entrada: crea la conexión y ensambla el modelo, la vista y el controlador
public class SistemaVentas {
	private static final String URL = "jdbc:postgresql://localhost:5432/inventario";
	private static final String USUARIO = "postgres";
	private static final String CLAVE = "postgres";

	public static void main(String[] args) {
		try (Connection conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
				Scanner entrada = new Scanner(System.in)) {
			ProductoDAO dao = new ProductoDAOPostgres(conexion);
			ServicioVentas servicio = new ServicioVentas(dao);
			VistaConsola vista = new VistaConsola(entrada);
			new ControladorVentas(servicio, vista).ejecutar();
		} catch (SQLException e) {
			System.out.println("No fue posible conectar con la base de datos: " + e.getMessage());
		}
	}
}
