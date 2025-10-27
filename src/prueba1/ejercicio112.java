package prueba1;
import java.util.Scanner;
public class ejercicio112 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		int num;
		int i=0;
		
		System.out.println("introduce un numero ");
		num=teclado.nextInt();
		
		while(num>0) {
			i = i + num;
			num--;
			}
			System.out.println(i);
			
		
		teclado.close();
	}

}
