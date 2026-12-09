import java.util.Scanner;

public class FacturacionAgua {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		// Tarifa hipotética por bloques (dólares por metro cúbico)
		final double PRECIO_BLOQUE1 = 0.30;   // de 0 a 15 m3
		final double PRECIO_BLOQUE2 = 0.45;   // de 16 a 30 m3
		final double PRECIO_BLOQUE3 = 0.70;   // más de 30 m3
		final double CARGO_FIJO_RESIDENCIAL = 2.00;
		final double CARGO_FIJO_COMERCIAL = 5.00;
		final double RECARGO_COMERCIAL = 0.20; // 20 % sobre el cargo por consumo
		final int UMBRAL_ALTO = 30;            // consumo que activa una alerta

		// Validación de la cantidad de clientes (do-while)
		int clientes;
		do {
			System.out.print("Número de clientes a facturar: ");
			clientes = entrada.nextInt();
			if (clientes <= 0) {
				System.out.println("La cantidad debe ser mayor que cero.");
			}
		} while (clientes <= 0);

		// Contadores y acumuladores del reporte
		double totalFacturado = 0;
		double mayorFactura = 0;
		int clienteMayor = 0;
		int residenciales = 0;
		int comerciales = 0;
		int consumosAltos = 0;

		// Procesamiento de cada cliente (for)
		for (int i = 1; i <= clientes; i++) {
			System.out.println("--- Cliente " + i + " ---");

			int tipo;
			do {
				System.out.print("Tipo (1 = residencial, 2 = comercial): ");
				tipo = entrada.nextInt();
			} while (tipo != 1 && tipo != 2);

			int consumo;
			do {
				System.out.print("Consumo del mes en m3: ");
				consumo = entrada.nextInt();
			} while (consumo < 0);

			// Cargo por consumo con bloques acumulativos (if-else if-else)
			// Cada bloque se cobra a su propio precio: un consumo de 20 m3
			// paga 15 m3 al precio del bloque 1 y solo 5 m3 al del bloque 2
			double cargoConsumo;
			if (consumo <= 15) {
				cargoConsumo = consumo * PRECIO_BLOQUE1;
			} else if (consumo <= 30) {
				cargoConsumo = 15 * PRECIO_BLOQUE1 + (consumo - 15) * PRECIO_BLOQUE2;
			} else {
				cargoConsumo = 15 * PRECIO_BLOQUE1 + 15 * PRECIO_BLOQUE2
						+ (consumo - 30) * PRECIO_BLOQUE3;
			}

			// Cargo fijo y recargo según el tipo de cliente (switch)
			double total;
			switch (tipo) {
				case 1:
					total = CARGO_FIJO_RESIDENCIAL + cargoConsumo;
					residenciales++;
					break;
				default:
					total = CARGO_FIJO_COMERCIAL + cargoConsumo * (1 + RECARGO_COMERCIAL);
					comerciales++;
			}

			System.out.printf("Total a pagar: %.2f%n", total);

			// Alerta de consumo alto (selección simple)
			if (consumo > UMBRAL_ALTO) {
				System.out.println("Alerta: consumo alto, se sugiere revisar fugas.");
				consumosAltos++;
			}

			// Acumulación y búsqueda del máximo
			totalFacturado += total;
			if (total > mayorFactura) {
				mayorFactura = total;
				clienteMayor = i;
			}
		}

		// Reporte final
		System.out.println("===== Resumen de facturación =====");
		System.out.printf("Total facturado: %.2f%n", totalFacturado);
		System.out.printf("Promedio por cliente: %.2f%n", totalFacturado / clientes);
		System.out.println("Residenciales: " + residenciales + "  Comerciales: " + comerciales);
		System.out.println("Consumos altos: " + consumosAltos);
		System.out.printf("Mayor factura: cliente %d con %.2f%n", clienteMayor, mayorFactura);
		entrada.close();
	}
}
