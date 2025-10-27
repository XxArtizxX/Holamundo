package prueba1;
import java.util.Scanner;
public class Eje24 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner teclado = new Scanner(System.in);
		
		Double sueldo;
		System.out.println("introduce tu numero ");
		sueldo=teclado.nextDouble();
		
		if (sueldo<1000) {
			System.out.println("la retencion es del 10% ");
		}else if(sueldo==1000) {
			System.out.println("la retencion es del 12% ");
		}else System.out.println("al ser mayor que 100 la retencion es del 14%");
		
		teclado.close();
		}
		
		
	}


