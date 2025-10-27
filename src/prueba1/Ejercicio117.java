package prueba1;
import java.util.Scanner;
public class Ejercicio117 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 System.out.print("Introduce un número entero: ");
		 Scanner teclado = new Scanner(System.in);
	        int n = teclado.nextInt();

	        int suma = 0;
	        int i = n;

	        
	        while (i >= 0) {
	            if (i % 2 == 0) {  
	                suma += i;
	            }
	            i--; 
	        }

	        
	        System.out.println("La suma de los números pares desde " + n + " hasta 0 es: " + suma);
	        
	        teclado.close();
	    }
	}
