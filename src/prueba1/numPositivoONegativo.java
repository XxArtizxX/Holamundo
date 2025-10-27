package prueba1;
import java.util.Scanner;
public class numPositivoONegativo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner teclado = new Scanner(System.in);
		
		int num1;
		
		System.out.println("introduce un numero");
		num1=teclado.nextInt();
		if(num1>0) {
			System.out.println("el numero es positivo");
		}else if(num1<0) {
			System.out.println("es negativo");
		}else {
			System.out.println("es cero");
		}
		teclado.close();
	}

}
