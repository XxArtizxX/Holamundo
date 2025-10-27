package prueba1;
import java.util.Scanner;
public class Metodo_estatico2 {

	public static void mostrarNombre(String nombre) {
		System.out.println("Hola " + nombre + "!");
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("Introduce tu nombre: ");
		String nombre = sc.nextLine();

		mostrarNombre(nombre);

		sc.close();
	}
}