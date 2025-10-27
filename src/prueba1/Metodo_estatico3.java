package prueba1;
import java.util.Scanner;
public class Metodo_estatico3 {

	public static int pedirNumero() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Introduce un número entero: ");
		int numero = sc.nextInt();
		sc.close();
		return numero;
	}
	public static boolean esPar(int n) {
		return n % 2 == 0;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int numero = pedirNumero();

		if (esPar(numero)) {
			System.out.println("El número " + numero + " es par.");
		} else {
			System.out.println("El número " + numero + " es impar.");
		}
	}
}