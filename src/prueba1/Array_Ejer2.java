package prueba1;
import java.util.Scanner;
public class Array_Ejer2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		String[] nombres = {"Ana", "Luis", "Pedro", "Ana", "Marta"};
		
		do {
			System.out.println("\n--- MENU PRINCIPAL ---");
			System.out.println("1. Salir");
			System.out.println("2. Mostrar lista");
			System.out.println("3. Pedir un nombre y contar las veces que aparece");
			System.out.println("4. Pedir un nombre y decir si existe");
			System.out.println("5.Eliminar. Pedir un nombre y en el lugar de ese nombre introducir “null”");
		}while (opcion != 5);
	}

}
