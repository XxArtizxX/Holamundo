package prueba1;
import java.util.Scanner;
public class Depurando {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int contador=0;
		
		contador++;
		System.out.println(contador);
		++contador;
		System.out.println(contador);
		System.out.println("introduce un entero");
		contador=sc.nextInt();
		
		sc.close();
	}

}
