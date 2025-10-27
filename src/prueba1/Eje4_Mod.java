package prueba1;
import java.util.Scanner;
public class Eje4_Mod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner teclado = new Scanner(System.in);

		int cant;
		int totalBilletes=0;
		int totalMonedas=0;
		int maxCantidad=0;
		String masRepetido= "";

		System.out.print("Introduce la cantidad de dinero: ");
		cant = teclado.nextInt();
		while(cant < 0) {
			System.out.print("Error, debe ser positivo. Introduce la cantidad de dinero: ");
			cant = teclado.nextInt();
		}

		// BILLETES DE 500
		if(cant/500 != 0) {
			int num = cant/500;
			System.out.println("Billetes de 500: " + num);
			totalBilletes += num;
			if(num > maxCantidad) {
				maxCantidad = num;
				masRepetido = "Billete de 500";
			}
			cant = cant % 500;
		}
		// BILLETES DE 200
		if(cant/200 != 0) {
			int num = cant/200;
			System.out.println("Billetes de 200: " + num);
			totalBilletes += num;
			if(num > maxCantidad) {
				maxCantidad = num;
				masRepetido = "Billete de 200";
			}
			cant = cant % 200;
		}
		// BILLETES DE 100
		if(cant/100 != 0) {
			int num = cant/100;
			System.out.println("Billetes de 100: " + num);
			totalBilletes += num;
			if(num > maxCantidad) {
				maxCantidad = num;
				masRepetido = "Billete de "
						+ "100";
			}
			cant = cant % 100;
		}
		// BILLETES DE 50
		if(cant/50 != 0) {
			int num = cant/50;
			System.out.println("Billetes de 50: " + num);
			totalBilletes += num;
			if(num > maxCantidad) {
				maxCantidad = num;
				masRepetido = "Billete de 50";
			}
			cant = cant % 50;
		}
		// BILLETES DE 20
		if(cant/20 != 0) {
			int num = cant/20;
			System.out.println("Billetes de 20: " + num);
			totalBilletes += num;
			if(num > maxCantidad) {
				maxCantidad = num;
				masRepetido = "Billete de 20";
			}
			cant = cant % 20;
		}
		// BILLETES DE 10
		if(cant/10 != 0) {
			int num = cant/10;
			System.out.println("Billetes de 10: " + num);
			totalBilletes += num;
			if(num > maxCantidad) {
				maxCantidad = num;
				masRepetido = "Billete de 10";
			}
			cant = cant % 10;
		}
		// BILLETES DE 5
		if(cant/5 != 0) {
			int num = cant/5;
			System.out.println("Billetes de 5: " + num);
			totalBilletes += num;
			if(num > maxCantidad) {
				maxCantidad = num;
				masRepetido = "Billete de 5";
			}
			cant = cant % 5;
		}
		// MONEDAS DE 2
		if(cant/2 != 0) {
			int num = cant/2;
			System.out.println("Monedas de 2: " + num);
			totalMonedas += num;
			if(num > maxCantidad) {
				maxCantidad = num;
				masRepetido = "Moneda de 2";
			}
			cant = cant % 2;
		}
		// MONEDAS DE 1
		if(cant/1 != 0) {
			int num = cant/1;
			System.out.println("Monedas de 1: " + num);
			totalMonedas += num;
			if(num > maxCantidad) {
				maxCantidad = num;
				masRepetido = "Moneda de 1";
			}
			cant = cant % 1;
		}

		// RESULTADOS FINALES
		System.out.println("Billetes totales: " + totalBilletes);
		System.out.println("Monedas totales: " + totalMonedas);
		System.out.println("El mas repetido es: " + masRepetido + " (" + maxCantidad + " veces)");

		teclado.close();
	}
}