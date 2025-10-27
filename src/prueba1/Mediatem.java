package prueba1;
import java.util.Scanner;
public class Mediatem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        final int MAX_TEMPS = 100;
        double[] temperaturas = new double[MAX_TEMPS];
        int contador = 0;
        double suma = 0;

        System.out.println("Introduce temperaturas (introduce -999 para terminar):");

       
        for (int i = 0; i < MAX_TEMPS; i++) {
            System.out.print("Temperatura " + (i + 1) + ": ");
            temperaturas[i] = sc.nextDouble();

            if (temperaturas[i] == -999) {
                break;
            }

            suma += temperaturas[i];
            contador++;
        }

        if (contador == 0) {
            System.out.println("No se introdujeron temperaturas válidas.");
            sc.close();
            return;
        }

        
        suma /= contador; 

        
        int mayores = 0, iguales = 0, menores = 0;

        for (int i = 0; i < contador; i++) {
            if (temperaturas[i] > suma) {
                mayores++;
            } else if (temperaturas[i] < suma) {
                menores++;
            } else {
                iguales++;
            }
        }

        
        System.out.println("\n📊 RESULTADOS:");
        System.out.println("Temperaturas introducidas: " + contador);
        System.out.println("Temperatura media: " + suma);
        System.out.println("Mayores que la media: " + mayores);
        System.out.println("Iguales a la media: " + iguales);
        System.out.println("Menores que la media: " + menores);

        sc.close();
    }
}