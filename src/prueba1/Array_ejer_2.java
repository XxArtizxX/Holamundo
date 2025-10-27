package prueba1;
import java.util.Scanner;
public class Array_ejer_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        double[] aNotas = new double[8];
        
        for (int i = 0; i < aNotas.length; i++) {
            System.out.print("Introduce la nota " + (i + 1) + ": ");
            aNotas[i] = sc.nextDouble();
            
            
            while (aNotas[i] < 0 || aNotas[i] > 10) {
                System.out.println(" Introduce un número válido ");
                aNotas[i] = sc.nextDouble();
            }
        }

        System.out.println("\n Notas introducidas:");
        for (int i = 0; i < aNotas.length; i++) {
            System.out.println("Nota " + (i + 1) + ": " + aNotas[i]);
        }

        sc.close();
    }
}

