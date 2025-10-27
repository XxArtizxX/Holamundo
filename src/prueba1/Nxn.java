package prueba1;
import java.util.Scanner;
public class Nxn {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner teclado = new Scanner(System.in);
		
		int num1;
		
		
		System.out.println("introduce un numero: ");
		num1=teclado.nextInt();
		int cuadrado = num1*num1;
		if(cuadrado>100) {
			int resultado = cuadrado - 100;
			 System.out.println("El cuadrado es mayor que 100. Resultado después de restar 100: " + resultado);
        } else {
            int diferencia = 100 - cuadrado;
            System.out.println("El cuadrado es menor o igual a 100. Falta " + diferencia + " para llegar a 100.");
        }

        teclado.close();
		}

}
