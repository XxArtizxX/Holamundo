package prueba1;
import java.util.Scanner;
public class For_EJE4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);

		System.out.print("Introduce un número mayor que 0: ");
		int n = teclado.nextInt();


		if (n <= 0) {
			System.out.println("El número debe ser mayor que 0.");
		} else {
			int factorial = 1; 
			for (int i = 1; i <= n; i++) {
				factorial *= i;
			}

			System.out.println("El factorial de " + n + " es: " + factorial);
		}

		teclado.close();
	}

}
