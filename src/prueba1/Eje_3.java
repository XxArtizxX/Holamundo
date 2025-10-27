package prueba1;
import java.util.Scanner;
public class Eje_3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		// Pedir fecha actual
		int diaActual, mesActual, añoActual;
		System.out.println("Ingrese la fecha actual:");

		// Validar día
		do {
			System.out.print("Día: ");
			diaActual = sc.nextInt();
			if (diaActual <= 0 || diaActual > 31) {
				System.out.println("Día inválido. Debe estar entre 1 y 31.");
			}
		} while (diaActual <= 0 || diaActual > 31);

		// Validar mes
		do {
			System.out.print("Mes: ");
			mesActual = sc.nextInt();
			if (mesActual <= 0 || mesActual > 12) {
				System.out.println(" Mes inválido. Debe estar entre 1 y 12.");
			}
		} while (mesActual <= 0 || mesActual > 12);

		// Validar año
		do {
			System.out.print("Año: ");
			añoActual = sc.nextInt();
			if (añoActual <= 0) {
				System.out.println(" Año inválido. Debe ser positivo.");
			}
		} while (añoActual <= 0);

		int extintoresRevisar = 0;
		int extintoresNoRevisar = 0;
		String continuar;

		do {
			// Pedir datos del extintor
			int numeroExtintor;
			int diaRevision, mesRevision, añoRevision;

			// Validar número del extintor
			do {
				System.out.print("Número del extintor: ");
				numeroExtintor = sc.nextInt();
				if (numeroExtintor <= 0) {
					System.out.println(" Número inválido. Debe ser mayor que 0.");
				}
			} while (numeroExtintor <= 0);

			System.out.println("Fecha de la última revisión:");

			// Validar día de revisión
			do {
				System.out.print("Día: ");
				diaRevision = sc.nextInt();
				if (diaRevision <= 0 || diaRevision > 31) {
					System.out.println(" Día inválido. Debe estar entre 1 y 31.");
				}
			} while (diaRevision <= 0 || diaRevision > 31);

			// Validar mes de revisión
			do {
				System.out.print("Mes: ");
				mesRevision = sc.nextInt();
				if (mesRevision <= 0 || mesRevision > 12) {
					System.out.println("Mes inválido. Debe estar entre 1 y 12.");
				}
			} while (mesRevision <= 0 || mesRevision > 12);

			// Validar año de revisión
			do {
				System.out.print("Año: ");
				añoRevision = sc.nextInt();
				if (añoRevision <= 0) {
					System.out.println(" Año inválido. Debe ser positivo.");
				}
			} while (añoRevision <= 0);

			// Calcular si ha pasado más de un año
			int diferenciaAño = añoActual - añoRevision;
			int necesitaRevision = 0; // 0 = no, 1 = sí

			if (diferenciaAño > 1) {
				necesitaRevision = 1;
			} else if (diferenciaAño == 1) {
				if (mesActual > mesRevision) {
					necesitaRevision = 1;
				} else if (mesActual == mesRevision) {
					if (diaActual >= diaRevision) {
						necesitaRevision = 1;
					}
				}
			}

			// Mostrar resultado y actualizar contadores
			switch (necesitaRevision) {
			case 1:
				System.out.println(" Este extintor necesita revisión");
				extintoresRevisar++;
				break;
			case 0:
				System.out.println(" Este extintor NO necesita revisión");
				extintoresNoRevisar++;
				break;
			}

			// Preguntar si quiere seguir
			System.out.print("¿Quiere Ud. seguir? Conteste S o N: ");
			continuar = sc.next();
		} while (continuar.equalsIgnoreCase("S"));

		// Mostrar contadores finales
		System.out.println("Extintores que hay que revisar: " + extintoresRevisar);
		System.out.println("Extintores que no hay que revisar: " + extintoresNoRevisar);

		sc.close();
	}
}