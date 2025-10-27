package prueba1;
import java.util.Scanner;
public class Tienda_de_Libros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner teclado = new Scanner(System.in);
        String Titulo[] = new String[20];
        int Precio[] = new int[20];
        int menu = 0;
        int pos = -1;
        int posPrecio = -1;
        
        Titulo[0] = "Nada";
        Titulo[1] = "Timidamente de la oscuridad a la luz";
        Titulo[2] = "Pajaros a golpes";
        Titulo[3] = "Caperucita Roja";
        Titulo[4] = "12 cuentos clasicos";
        Titulo[5] = "Pepe y Mila";
        Titulo[6] = "Enojaos";
        Titulo[7] = "En casa vacia";
        Titulo[8] = "123";
        Titulo[9] = "Dia negro";
        Titulo[10] = "El Hobbit";
        Titulo[11] = "Calle Judia";

        Precio[0] = 15;
        Precio[1] = 12;
        Precio[2] = 15;
        Precio[3] = 25;
        Precio[4] = 19;
        Precio[5] = 17;
        Precio[6] = 25;
        Precio[7] = 13;
        Precio[8] = 11;
        Precio[9] = 18;
        Precio[10] = 25;
        Precio[11] = 35;
        
        do {
            System.out.println("\n----- MENÚ PRINCIPAL -----");
            System.out.println("1.- Mostrar el título de todos los libros.");
            System.out.println("2.- Mostrar el título y el precio de todos los libros.");
            System.out.println("3.- Mostrar el precio de un libro.");
            System.out.println("4.- Introducir un nuevo libro.");
            System.out.println("5.- Eliminar un libro.");
            System.out.println("6.- Modificar el precio de un libro.");
            System.out.println("7.- Modificar el título de un libro.");
            System.out.println("8.- Salir del programa.");
            System.out.print("\n¿Qué quieres hacer? ");
            menu = teclado.nextInt();
            teclado.nextLine();

			switch(menu) {
			case 1:
				for(int i=0; i<Titulo.length;i++) {
					if(Titulo[i]!=null) {
						System.out.println(Titulo[i]);
					} 
				}
				break;
			case 2:
				break;
			case 3:
				break;
			case 4:
				break;
			case 5:
				System.out.print("¿Cuál es el título del libro a eliminar? ");
				String eliminar = teclado.nextLine();

				for (int i = 0; i < Titulo.length; i++) {
					if (Titulo[i] != null && Titulo[i].equalsIgnoreCase(eliminar)) {
						pos = i;
						break;
					}
				}
				if (pos == -1) {
					System.out.println("El libro no existe.");
				} else {
					for (int i = pos; i < Titulo.length - 1; i++) {
						Titulo[i] = Titulo[i + 1];
						Precio[i] = Precio[i + 1];
					}
					Titulo[Titulo.length - 1] = null;
					Precio[Precio.length - 1] = 0;
					System.out.println("El libro ha sido eliminado.");
				}
				break;
			case 6:
				System.out.print("¿Cuál es el título del libro a modificar?");
				String modTitulo = teclado.nextLine();

				for (int i = 0; i < Titulo.length; i++) {
					if (Titulo[i] != null && Titulo[i].equalsIgnoreCase(modTitulo)) {
						posPrecio = i;
						break;
					}
				}
				if (posPrecio == -1) {
					System.out.println("El libro no existe.");
				} else {
					System.out.println("El precio actual del libro \"" + Titulo[posPrecio] + "\" es " + Precio[posPrecio] + " euros.");
					System.out.print("Introduce el nuevo precio: ");
					int nuevoPrecio = teclado.nextInt();

					teclado.nextLine();
					Precio[posPrecio] = nuevoPrecio;
					System.out.println("El precio ha sido actualizado.");
				}
				break;
			case 7:

                System.out.print("¿Cuál es el título del libro a modificar? ");
                String tituloViejo = teclado.nextLine();
                int posTitulo = -1;
                for (int i = 0; i < Titulo.length; i++) {
                    if (Titulo[i] != null && Titulo[i].equalsIgnoreCase(tituloViejo)) {
                        posTitulo = i;
                        break;
                    }
                }
                if (posTitulo == -1) {
                    System.out.println("El libro no existe.");
                } else {
                    System.out.print("Introduce el nuevo título: ");
                    String tituloNuevo = teclado.nextLine();
                    Titulo[posTitulo] = tituloNuevo;
                    System.out.println("El título ha sido modificado correctamente.");
                }
                break;
			case 8:
				System.out.println("AGUR");
				break;
			}
		}while(menu!=8);

		teclado.close();
	}

}
