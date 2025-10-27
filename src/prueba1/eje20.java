package prueba1;

import java.util.Scanner;

public class eje20 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner teclado = new Scanner(System.in);
		
		int num1; 
		
		System.out.println("ingresa un numero");
		
		num1=teclado.nextInt();
		
		if(num1 %2 ==0) {
			System.out.println("el numero es par");
			
		}else {
			System.out.println("el numero es impar");
		}
		teclado.close();
	}

}
