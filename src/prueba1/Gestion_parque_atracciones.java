package prueba1;
import java.util.Scanner;
public class Gestion_parque_atracciones {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int precioAdulto = 12;
		int precioNino = 6;
		int precioVip = 20;

		int entradasAdulto = 0;
		int entradasNino = 0;
		int entradasVip = 0;
		int ingresosTotales = 0;

		int opcion = 0;

		do {
			System.out.println("\n--- MENU PRINCIPAL ---");
			System.out.println("1. Vender entrada Adulto");
			System.out.println("2. Vender entrada Niño");
			System.out.println("3. Vender entrada VIP");
			System.out.println("4. Ver resumen del dia");
			System.out.println("5. Dibujar montaña rusa");
			System.out.println("6. Comprobar tipo de cliente");
			System.out.println("7. Salir");
			System.out.print("Elige una opcion: ");
			opcion = sc.nextInt();

			switch (opcion) {
			case 1:
				entradasAdulto++;
				ingresosTotales += precioAdulto;
				System.out.println("Entrada de Adulto vendida correctamente.");
				break;

			case 2:
				entradasNino++;
				ingresosTotales += precioNino;
				System.out.println("Entrada de Niño vendida correctamente.");
				break;

			case 3:
				entradasVip++;
				ingresosTotales += precioVip;
				System.out.println("Entrada VIP vendida correctamente.");
				break;

			case 4:
				int totalEntradas = entradasAdulto + entradasNino + entradasVip;
				System.out.println("\n--- RESUMEN DEL DIA ---");
				System.out.println("Entradas Adulto: " + entradasAdulto);
				System.out.println("Entradas Niño: " + entradasNino);
				System.out.println("Entradas VIP: " + entradasVip);
				System.out.println("Total entradas vendidas: " + totalEntradas);
				System.out.println("Ingresos Totales: " + ingresosTotales + " €");
				break;

			case 5:
				int altura = 0;
				do {
					System.out.print("Introduce la altura de la montaña (3-15): ");
					altura = sc.nextInt();
				} while (altura < 3 || altura > 15);

				for (int i = 1; i <= altura; i++) {
					for (int j = 1; j <= i; j++) {
						System.out.print("*");
					}
					System.out.println();
				}

				for (int i = altura - 1; i >= 1; i--) {
					for (int j = 1; j <= i; j++) {
						System.out.print("*");
					}
					System.out.println();
				}
				break;

			case 6:
				String cliente = "";
				sc.nextLine(); 
				do {
					System.out.print("Introduce tipo de cliente (adulto, niño, vip): ");
					cliente = sc.nextLine();
					if (!cliente.equals("adulto") &&
							!cliente.equals("niño") &&
							!cliente.equals("vip")) {
						System.out.println("Tipo no valido. Intenta de nuevo.");
					}
				} while (!cliente.equals("adulto") &&
						!cliente.equals("niño") &&
						!cliente.equals("vip"));

				System.out.println("Cliente registrado como: " + cliente);
				break;

			case 7:
				System.out.println("Saliendo del programa... ¡Hasta pronto!");
				break;

			default:
				System.out.println("Opcion no valida. Intenta otra vez.");
			}

		} while (opcion != 7);

		sc.close();
	}
}