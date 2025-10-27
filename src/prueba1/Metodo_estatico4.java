package prueba1;
import java.util.Scanner;
public class Metodo_estatico4 {

	public static int sumar(int a, int b) {
		return a + b;
	}
	public static int restar(int a, int b) {
		return a - b;
	}
	public static int multiplicar(int a, int b) {
		return a * b;
	}
	public static double dividir(int a, int b) {
		if (b == 0) {
			System.out.println("Error: no se puede dividir entre cero.");
			return 0;
		}
		return (double) a / b;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int num1,num2;
		System.out.print("Introduce el primer número: ");
		num1 = sc.nextInt();

		System.out.print("Introduce el segundo número: ");
		num2 = sc.nextInt();

		System.out.println("\n--- Menú de operaciones ---");
		System.out.println("1. Sumar");
		System.out.println("2. Restar");
		System.out.println("3. Multiplicar");
		System.out.println("4. Dividir");
		System.out.print("Elige una opción: ");
		int opcion = sc.nextInt();

		switch (opcion) {
		case 1:
			System.out.println("Resultado: " + sumar(num1, num2));
			break;
		case 2:
			System.out.println("Resultado: " + restar(num1, num2));
			break;
		case 3:
			System.out.println("Resultado: " + multiplicar(num1, num2));
			break;
		case 4:
			System.out.println("Resultado: " + dividir(num1, num2));
			break;
		default:
			System.out.println("Opción no válida.");
		}

		sc.close();
	}
}