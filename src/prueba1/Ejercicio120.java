package prueba1;
import java.util.Scanner;
public class Ejercicio120 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		 System.out.print("Introduce un número entero n: ");
	        int n = teclado.nextInt();

	        if (n <= 0) {
	            System.out.println("Debes introducir un número mayor que 0.");
	        } else {
	            System.out.println("Serie de Fibonacci con " + n + " términos:");

	            int a = 0; 
	            int b = 1; 
	            int contador = 0;

	            while (contador < n) {
	                System.out.print(a +" ");
	                int siguiente = a + b;
	                a = b;
	                b = siguiente;
	                contador++;
	            }
	        }

	        teclado.close();
        
	}

}
