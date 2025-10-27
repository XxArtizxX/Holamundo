package prueba1;
import java.util.Scanner;
public class Ejercicio45 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		char c;
		System.out.print("Introduce una letra: ");
		c=teclado.next().toUpperCase().charAt(0);
		switch (c) {
		case 'L':
			System.out.println("Lunes");
			break;
		case 'M':
			System.out.println("Martes");
			break;
		case 'X':
			System.out.println("Miércoles");
			break;
		case 'J':
			System.out.println("Jueves");
			break;
		case 'V':
			System.out.println("Viernes");
			break;
		case 'S':
			System.out.println("Sábado");
			break;
		case 'D':
			System.out.println("Domingo");
			break;
		default:
			System.out.println("ERROR");
		}


		teclado.close();
	}

}
