import java.util.Scanner;

public class CajeroAutomatico {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		final int PIN_CORRECTO = 4826;     // solo para la simulación
		final int MAX_INTENTOS = 3;
		final int LIMITE_DIARIO = 500;      // dólares por día
		double saldo = 1200.00;
		int retiradoHoy = 0;
		int transacciones = 0;

		// 1. Autenticación con intentos limitados (while, contador y bandera)
		int intentos = 0;
		boolean autenticado = false;
		while (intentos < MAX_INTENTOS && !autenticado) {
			System.out.print("Ingrese su PIN: ");
			int pin = entrada.nextInt();
			intentos++;
			if (pin == PIN_CORRECTO) {
				autenticado = true;
			} else {
				System.out.println("PIN incorrecto. Intentos restantes: "
						+ (MAX_INTENTOS - intentos));
			}
		}

		if (!autenticado) {
			System.out.println("Tarjeta retenida. Comuníquese con su banco.");
			entrada.close();
			return;
		}

		// 2. Menú de operaciones (do-while y switch)
		int opcion;
		do {
			System.out.println("1. Saldo  2. Retiro  3. Depósito  0. Salir");
			System.out.print("Opción: ");
			opcion = entrada.nextInt();

			switch (opcion) {
				case 1:
					System.out.printf("Saldo disponible: %.2f%n", saldo);
					break;
				case 2:
					System.out.print("Monto a retirar (múltiplo de 10): ");
					int retiro = entrada.nextInt();
					// Reglas verificadas en orden (if-else if-else)
					if (retiro <= 0 || retiro % 10 != 0) {
						System.out.println("Monto no válido.");
					} else if (retiro > saldo) {
						System.out.println("Saldo insuficiente.");
					} else if (retiradoHoy + retiro > LIMITE_DIARIO) {
						System.out.println("Supera el límite diario. Disponible hoy: "
								+ (LIMITE_DIARIO - retiradoHoy));
					} else {
						saldo -= retiro;
						retiradoHoy += retiro;
						transacciones++;
						int billetes20 = retiro / 20;
						int billetes10 = (retiro % 20) / 10;
						System.out.println("Entregados: " + billetes20 + " billetes de 20 y "
								+ billetes10 + " de 10.");
						System.out.printf("Nuevo saldo: %.2f%n", saldo);
					}
					break;
				case 3:
					System.out.print("Monto a depositar: ");
					int deposito = entrada.nextInt();
					if (deposito > 0) {
						saldo += deposito;
						transacciones++;
						System.out.printf("Depósito registrado. Nuevo saldo: %.2f%n", saldo);
					} else {
						System.out.println("Monto no válido.");
					}
					break;
				case 0:
					System.out.println("Gracias por utilizar el cajero.");
					break;
				default:
					System.out.println("Opción no válida.");
			}
		} while (opcion != 0);

		System.out.println("Transacciones realizadas: " + transacciones);
		entrada.close();
	}
}
