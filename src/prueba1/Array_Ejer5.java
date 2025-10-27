package prueba1;
import java.util.Scanner;
public class Array_Ejer5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
		double[] tempC = new double[7];
		double suma = 0;


		for (int i = 0; i < dias.length; i++) {
			System.out.print("Introduce la temperatura del " + dias[i] + " (ºC): ");
			tempC[i] = sc.nextDouble();
			suma += tempC[i];
		}


		double mediaC = suma / 7;
		double mediaF = mediaC * 9 / 5 + 32;


		double max = tempC[0], min = tempC[0];
		int diaMax = 0, diaMin = 0;
		for (int i = 1; i < tempC.length; i++) {
			if (tempC[i] > max) {
				max = tempC[i];
				diaMax = i;
			}
			if (tempC[i] < min) {
				min = tempC[i];
				diaMin = i;
			}
		}

		System.out.println("\n--- RESULTADOS ---");
		System.out.printf("Media semanal: %.2f ºF\n", mediaF);
		System.out.println("Día más caluroso: " + dias[diaMax] + " (" + max + " ºC)");
		System.out.println("Día más frío: " + dias[diaMin] + " (" + min + " ºC)");

		System.out.println("\nDías por encima de la media:");
		for (int i = 0; i < dias.length; i++) {
			if (tempC[i] > mediaC) {
				System.out.println("- " + dias[i] + " (" + tempC[i] + " ºC)");
			}
		}

		System.out.println("\nDías por debajo de la media:");
		for (int i = 0; i < dias.length; i++) {
			if (tempC[i] < mediaC) {
				System.out.println("- " + dias[i] + " (" + tempC[i] + " ºC)");
			}
		}

		sc.close();
	}
}