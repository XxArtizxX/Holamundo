package prueba1;

import java.util.Scanner;

public class Eje30 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		Double euros;
		Double Tipointeres;
		Double tiempo;
		
		System.out.println("pon la cantidad de euros ");
		euros=teclado.nextDouble();
		System.out.println("pon la cantidad de Tipointeres en ");
		Tipointeres=teclado.nextDouble();
		System.out.println("pon el periodo de tiempo en dias por pantalla ");
		tiempo=teclado.nextDouble();
		
		System.out.println("El interes de la cantidad proporcionada con el tipo interes y el tiempo dados es: " + (euros*Tipointeres*tiempo)/(360*100)+("%"));
		
		teclado.close();
		
	}

}
