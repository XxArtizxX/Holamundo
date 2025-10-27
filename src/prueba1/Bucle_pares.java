package prueba1;
import java.util.Scanner;
public class Bucle_pares {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		int num1;
		int contador=0;
		
		System.out.println("introduce un numero ");
		num1=teclado.nextInt();
		
		while(contador<=num1) {
				
			if(contador%2==0) {
				System.out.println(contador);
			}
			contador++;
		}
		teclado.close();
		
	}

}
