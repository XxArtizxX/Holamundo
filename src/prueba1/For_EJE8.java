package prueba1;
import java.util.Scanner;
public class For_EJE8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		int edad, opcion;
		float precio1, precio2;
		String dni, nombre, apellido, libro, decision;

		System.out.print("Introduce tu nombre: ");
		nombre = teclado.next();
		System.out.print("Introduce tu apellido: ");
		apellido = teclado.next();
		System.out.print("Introduce tu DNI: ");
		dni = teclado.next();

		System.out.print("Introduce tu edad: ");
		edad = teclado.nextInt();

		if(edad<=18) {
			System.out.println("Debes tener más de 18 años.");
		}else {

			System.out.println("\n Bienvenido " + nombre + " " + apellido + ".");
			do {
				System.out.println("Elige una opción.");
				System.out.println("1. Comprar libro");
				System.out.println("2. Comprobar si hay stock");
				System.out.println("3. Salir del programa");
				opcion = teclado.nextInt();

				switch(opcion) {
				case 1:
					System.out.print("Introduce el primer precio: ");
					precio1 = teclado.nextFloat();
					while(precio1<=0) {
						System.out.print("El precio no puede ser negativo.");
						System.out.print("Introduce el primer precio: ");
						precio1 = teclado.nextFloat();
					}
					System.out.print("Introduce el primer precio: ");
					precio2 = teclado.nextFloat();
					while(precio2<=0) {
						System.out.print("El precio no puede ser negativo.");
						System.out.print("Introduce el primer precio: ");
						precio2 = teclado.nextFloat();
					}

					System.out.println("Total: " + (precio1+precio2));

					break;
				case 2:

					System.out.print("Inserta el nombre de un libro: ");
					libro = teclado.next();

					if(libro.equalsIgnoreCase("TIBURON")) {
						System.out.println("Ese libro está disponible.");
					}else {
						System.out.println("Introduce un nombre de libro válido.");
					}

					break;
				case 3:
					System.exit(0);
					break;
				default:
					System.out.println("Introduce una opción válida.");
					break;
				}
				do {
					System.out.println("¿Quieres salir del programa?");
					decision = teclado.next();

					if(decision.equalsIgnoreCase("NO")) {
						System.out.println("Volvemos al menú. \n");
					}else if(decision.equalsIgnoreCase("SI")){
						System.out.println("Hasta pronto y muchas gracias!");
						opcion=3;
					}else {
						System.out.println("Introduce una opción válida.");
					}
				}while(!decision.equalsIgnoreCase("NO") && !decision.equalsIgnoreCase("SI"));
			}while(opcion!=3);

			teclado.close();
		}


	}}


