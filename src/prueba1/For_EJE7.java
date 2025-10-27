package prueba1;
import java.util.Scanner;
public class For_EJE7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		String nombre;
		int opcion ;

		System.out.println("Introduzca su nombre");
		nombre=teclado.next();
		System.out.println("Bienvenido "+ nombre+" ¿Que quieres hacer?");

		do {
			System.out.println("\n1.- Operaciones basicas");
			System.out.println("2.- Operaciones complejas");
			System.out.println("3.- Terminar programa");
			opcion=teclado.nextInt();

			switch(opcion){
			case 1:
				char opcion2;
				double num1,num2;
					System.out.println("\na. Suma");
					System.out.println("b. Resta");
					System.out.println("c. Multiplicacion");
					System.out.println("d. Division");
					opcion2=teclado.next().charAt(0);

					switch(opcion2) {

					case 'a':
						System.out.println("Introduzca el primer numero");
						num1=teclado.nextDouble();
						System.out.println("Introduzca el segundo numero");
						num2=teclado.nextDouble();
						System.out.println("El resultado de --> "+num1+"+"+num2+" es: "+(num1+num2));
						break;

					case 'b':
						System.out.println("Introduzca el primer numero");
						num1=teclado.nextDouble();
						System.out.println("Introduzca el segundo numero");
						num2=teclado.nextDouble();
						System.out.println("El resultado de --> "+num1+"-"+num2+" es: "+(num1-num2));
						break;

					case 'c':
						System.out.println("Introduzca el primer numero");
						num1=teclado.nextDouble();
						System.out.println("Introduzca el segundo numero");
						num2=teclado.nextDouble();
						System.out.println("El resultado de --> "+num1+"*"+num2+" es: "+(num1*num2));
						break;

					case 'd':
						System.out.println("Introduzca el primer numero");
						num1=teclado.nextDouble();
						System.out.println("Introduzca el segundo numero");
						num2=teclado.nextDouble();

						while(num2==0) {
							System.out.println("El no puede ser 0");
							System.out.println("Introduzca el segundo numero");
							num2=teclado.nextDouble();
						}

						System.out.println("El resultado de --> "+num1+"/"+num2+" es: "+(num1/num2));
						break;

					}

				break;

			case 2:
				double num4;
				int exponente;
				char opcion3;

				
					System.out.println("\na. Potencias");
					System.out.println("b. Raíz cuadrada");
					opcion3=teclado.next().charAt(0);

					switch(opcion3) {

					case 'a':
						System.out.println("Introduzca un numero");
						num4=teclado.nextDouble();
						System.out.println("Introduzca el exponente");
						exponente=teclado.nextInt();
						System.out.println(num4 + " elevado a " + exponente + " = " + Math.pow(num4, exponente));
						break;

					case 'b':
						System.out.println("Introduzca un numero");
						num4=teclado.nextInt();

						while(num4<0) {
							System.out.println("El numero debe ser positivo");
							System.out.println("Introduzca un numero");
							num4=teclado.nextInt();
						}

						System.out.println("La raiz cuadrada de "+ num4  + " = " + Math.sqrt(num4));
						break;
					}

				break;

			default:
				System.out.println("Muchas gracias y hasta pronto.");
				break;
			}


		}while(opcion!=3);

		teclado.close();
	}
}