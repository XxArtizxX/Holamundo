package prueba1;
import java.util.Scanner;
public class Examen_correct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int opcion, contadora=0, contadorn=0, contadorv=0;
		double a=12,n=6,v=20;
		String tipocliente;
		System.out.println("Los precios de las entradas son los siguientes: ");
		System.out.println("Adulto: 12$");
		System.out.println("Niño: 6$");
		System.out.println("VIP: 20$");
		System.out.println("1.Vender entrada adulto");
		System.out.println("2.Vender entrada niño");
		System.out.println("3.Vender entrada VIP");
		System.out.println("4.Ver resumen del dia");
		System.out.println("5.Dibujar montaña rusa");
		System.out.println("6.Comprobar tipo de cliente");
		System.out.println("7.Salir");
		opcion=sc.nextInt();
		while(opcion>0 || opcion<8)
			switch(opcion) {
			case 1:
				contadora++;
				System.out.println("Has escogido "+contadora+ " entrada de adulto");
				System.out.println("El precio de las entradas de adulto hasta el momento es de "+(a*contadora));
				System.out.println("1.Vender entrada adulto");
				System.out.println("2.Vender entrada niño");
				System.out.println("3.Vender entrada VIP");
				System.out.println("4.Ver resumen del dia");
				System.out.println("5.Dibujar montaña rusa");
				System.out.println("6.Comprobar tipo de cliente");
				System.out.println("7.Salir");
				opcion=sc.nextInt();
				break;
			case 2:
				contadorn++;
				System.out.println("Has escogido "+contadorn+ " entrada de niño");
				System.out.println("El precio de las entradas de niño hasta el momento es de "+(n*contadorn));
				System.out.println("1.Vender entrada adulto");
				System.out.println("2.Vender entrada niño");
				System.out.println("3.Vender entrada VIP");
				System.out.println("4.Ver resumen del dia");
				System.out.println("5.Dibujar montaña rusa");
				System.out.println("6.Comprobar tipo de cliente");
				System.out.println("7.Salir");
				opcion=sc.nextInt();
				break;
			case 3:
				contadorv++;
				System.out.println("Has escogido "+contadorv+ " entrada VIP");
				System.out.println("El precio de las entradas VIP hasta el momento es de "+(v*contadorv));
				System.out.println("1.Vender entrada adulto");
				System.out.println("2.Vender entrada niño");
				System.out.println("3.Vender entrada VIP");
				System.out.println("4.Ver resumen del dia");
				System.out.println("5.Dibujar montaña rusa");
				System.out.println("6.Comprobar tipo de cliente");
				System.out.println("7.Salir");
				opcion=sc.nextInt();
				break;
			case 4:
				int sumaentradas=contadora+contadorn+contadorv;
				double suma=(a*contadora)+(n*contadorn)+(v*contadorv);
				System.out.println("Este ha sido el total de entradas que has comprado "+sumaentradas);
				System.out.println("El total a pagar es "+suma);
				break;
			case 5:
				int altura;
				System.out.println("Que altura quiere que tenga la montaña rusa? (Entre 3 y 15)");
				altura=sc.nextInt();
				while(altura<3 || altura>15) {
					System.out.println("La montaña no debe ser inferior a 3 metros ni superior a 15 metros");
					altura=sc.nextInt();
				}

				for(int i=1;i<=altura;i++) {
					for(int j=1; j<=i; j++) {
						System.out.print("*");
					}
					System.out.println();
				}
				for(int i=altura-1;i>=1;i--) {
					for(int j=1; j<=i; j++) {
						System.out.println("*");
					}
					System.out.println();
				}
				break;
			case 6: 
				System.out.println("¿Que tipo de cliente eres?");
				tipocliente=sc.next();

				do {

					if(tipocliente.equalsIgnoreCase("adulto")) {
						System.out.println("Eres un adulto");
					}else if(tipocliente.equalsIgnoreCase("niño")) {
						System.out.println("Eres un niño");
					}else if(tipocliente.equalsIgnoreCase("vip")) {
						System.out.println("Eres vip");
					}else {
						System.out.println("Esta categoria no esta en nuestro sistema");
						System.out.println("¿Que tipo de cliente es?");
						tipocliente=sc.next();}
				}while(!tipocliente.equalsIgnoreCase("adulto")||!tipocliente.equalsIgnoreCase("niño")||!tipocliente.equalsIgnoreCase("vip"));
				break;
			case 7:
				System.out.println("Gracias por visitar nuestra pagina web");
			default: 		
				do {
					System.out.println("Escoge una de las opciones!");
					System.out.println("Los precios de las entradas son los siguientes: ");
					System.out.println("Adulto: 12$");
					System.out.println("Niño: 6$");
					System.out.println("VIP: 20$");
					System.out.println("1.Vender entrada adulto");
					System.out.println("2.Vender entrada niño");
					System.out.println("3.Vender entrada VIP");
					System.out.println("4.Ver resumen del dia");
					System.out.println("5.Dibujar montaña rusa");
					System.out.println("6.Comprobar tipo de cliente");
					System.out.println("7.Salir");
					opcion=sc.nextInt();
				}while(opcion<0 || opcion>7);
			}

	}

}
