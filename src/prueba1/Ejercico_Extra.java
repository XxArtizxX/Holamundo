package prueba1;
import java.util.Scanner;
public class Ejercico_Extra {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		String nombre, contrasena;
		int edad = 0;
		String opcion = "";


		do {
			System.out.print("Introduce tu nombre: ");
			nombre = sc.next();
			System.out.print("Introduce la contraseña: ");
			contrasena = sc.next();

			if (!contrasena.equals("program")) {
				System.out.println("Error: Contraseña incorrecta. Intenta de nuevo.\n");
			}
		} while (!contrasena.equals("program"));


		System.out.print("Introduce tu edad: ");
		edad = sc.nextInt();

		if (edad < 18) {
			System.out.println("No tienes acceso al sistema.");
		} else {
			System.out.println("Bienvenido/a " + nombre + "!");

			do {

				System.out.println("\n--- MENÚ ---");
				System.out.println("1. Sumar números");
				System.out.println("2. Comprobar si existe la letra A");
				System.out.println("3. Salir");
				System.out.print("Elige una opción: ");
				opcion = sc.next();

				switch (opcion) {
				case "1":
					int num1, num2, suma;
					do {
						System.out.print("Introduce el primer número: ");
						num1 = sc.nextInt();
						System.out.print("Introduce el segundo número: ");
						num2 = sc.nextInt();
						suma = num1 + num2;
						if (suma < 0) {
							System.out.println("La suma es negativa, vuelve a intentarlo.\n");
						}
					} while (suma < 0);
					System.out.println("La suma es: " + suma);
					break;

				case "2":
					System.out.print("Introduce una palabra: ");
					String palabra = sc.next();
					String palabraMinus = palabra.toLowerCase();
					int i = 0;
					int contieneA = 0;


					while (i < palabraMinus.length()) {
						if (palabraMinus.charAt(i) == 'a') {
							contieneA = 1; 
						}
						i++;
					}

					if (contieneA == 1) {
						System.out.println("Contiene la letra A:");
						for (int j = 0; j < 5; j++) {
							System.out.println(palabra);
						}
					} else {
						System.out.println("No contiene la letra A.");
					}
					break;

				case "3":
					System.out.println("Saliendo del programa...");
					break;
				}

				if (!opcion.equals("3")) {
					System.out.println("\n¿Deseas volver al menú? (S/N): ");
					String respuesta = sc.next();
					if (respuesta.equalsIgnoreCase("N")) {
						opcion = "3";
					}
				}

			} while (!opcion.equals("3"));
		}

		sc.close();
	}
}