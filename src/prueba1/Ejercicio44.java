package prueba1;
import java.util.Scanner;
public class Ejercicio44 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		String nombre;
		int opcion;
		System.out.println("Introduce tu nombre");

		nombre=teclado.next().toUpperCase().substring(0);
		System.out.println("hola "+ nombre);
		do {
			System.out.println("introduce una opcion");
			opcion=teclado.nextInt();
			switch (opcion) {
			case 1:
				System.out.println("1.opcion");
				break;
			case 2:
				System.out.println("2.opcion");
				break;
			case 3:
				System.out.println("3.opcion");
				break;
			case 4:
				System.out.println("4.ocion");
				break;
			case 5:
				System.out.println("5.opcion");
				break;

			default:
				System.out.println("ERROR");
			}
		}while(opcion!=0);


		teclado.close();
	}

}
