package prueba1;
import java.util.Scanner;
public class Bucle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		int num1;
		
		System.out.println("introduce un numero");
		num1=teclado.nextInt();
		while(num1<0) {
			System.out.println("el numero debe ser positivo");
			System.out.println("introduce un numero");
			num1=teclado.nextInt();
		}
		while(num1>=0) {
			System.out.println(num1);
			num1--;
			
		}
		
		teclado.close();
		
	}

}
