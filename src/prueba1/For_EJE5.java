package prueba1;
import java.util.Scanner;
public class For_EJE5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		int num;
		System.out.println("introduce un numero ");
		num=teclado.nextInt();
		if (num == 0) {
            System.out.println("El número tiene 1 dígito.");
        } else {
            
            if (num < 0) {
                num = -num;
            }

            int contador = 0;

           
            for (; num > 0; num /= 10) {
                contador++;
            }

            System.out.println("El número tiene " + contador + " dígitos.");
        }

		teclado.close();
	}

}
