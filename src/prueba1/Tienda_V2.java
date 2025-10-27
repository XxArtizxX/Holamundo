package prueba1;
import java.util.Scanner;

public class Tienda_V2 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		
		String[] articulos = new String[50];
		double[] precios = new double[50];
		int contador = 0;
		int menu = 0;
		int pos;
		String nombre;
		double precio;
		double nuevoPrecio;
		String respuesta;
		String confirm;

		do {
			System.out.println("***********************************************");
			System.out.println("1.- Añadir artículos y precios");
			System.out.println("2.- Mostrar productos de la tienda");
			System.out.println("3.- Obtener el precio de un producto");
			System.out.println("4.- Obtener el IVA de un producto");
			System.out.println("5.- Modificar el precio de un producto");
			System.out.println("6.- Eliminar un producto");
			System.out.println("7.- Ordenar por precio");
			System.out.println("8.- Salir");
			System.out.print("¿Qué quieres hacer? ");
			menu = sc.nextInt();
			sc.nextLine();
			
			if (menu == 1) {
				contador = anadirArticulos(sc, articulos, precios, contador);
			} else if (menu == 2) {
				mostrarProductos(articulos, precios, contador);
			} else if (menu == 3) {
				obtenerPrecio(sc, articulos, precios, contador);
			} else if (menu == 4) {
				obtenerIVA(sc, articulos, precios, contador);
			} else if (menu == 5) {
				modificarPrecio(sc, articulos, precios, contador);
			} else if (menu == 6) {
				contador = eliminarProducto(sc, articulos, precios, contador);
			} else if (menu == 7) {
				System.out.println("AGUR ");
			} else if (menu == 8) {
				System.out.println("AGUR ");
			} else {
				System.out.println("Opción no válida.");
			}

		} while (menu != 8);

		sc.close();
	}

	
	public static int anadirArticulos(Scanner sc, String[] articulos, double[] precios, int contador) {
		String nombre, respuesta;
		double precio;
		if (contador >= 50) {
			System.out.println("Error: el inventario está lleno.");
		} else {
			do {
				System.out.print("Introduce el nombre del artículo: ");
				nombre = sc.nextLine();
				System.out.print("Introduce el precio: ");
				precio = sc.nextDouble();
				sc.nextLine();

				articulos[contador] = nombre;
				precios[contador] = precio;
				contador++;

				if (contador >= 50) {
					System.out.println("Inventario lleno, no se pueden añadir más artículos.");
					break;
				}

				System.out.print("¿Deseas añadir otro artículo? (s/n): ");
				respuesta = sc.nextLine();
			} while (respuesta.equalsIgnoreCase("s"));
		}
		return contador;
	}

	
	public static void mostrarProductos(String[] articulos, double[] precios, int contador) {
		if (contador == 0) {
			System.out.println("No hay productos en la tienda.");
		} else {
			System.out.println("Productos disponibles:");
			for (int i = 0; i < contador; i++) {
				System.out.println((i + 1) + ". " + articulos[i] + " - " + precios[i] + " €");
			}
		}
	}

	
	public static void obtenerPrecio(Scanner sc, String[] articulos, double[] precios, int contador) {
		if (contador == 0) {
			System.out.println("No hay productos en la tienda.");
		} else {
			System.out.print("Introduce el nombre del producto: ");
			String nombre = sc.nextLine();
			int pos = -1;
			for (int i = 0; i < contador; i++) {
				if (articulos[i].equalsIgnoreCase(nombre)) {
					pos = i;
				}
			}
			if (pos == -1) {
				System.out.println("Error: producto no encontrado.");
			} else {
				System.out.println("El precio de " + articulos[pos] + " es " + precios[pos] + " €");
			}
		}
	}

	
	public static void obtenerIVA(Scanner sc, String[] articulos, double[] precios, int contador) {
		if (contador == 0) {
			System.out.println("No hay productos en la tienda.");
		} else {
			System.out.print("Introduce el nombre del producto: ");
			String nombre = sc.nextLine();
			int pos = -1;
			for (int i = 0; i < contador; i++) {
				if (articulos[i].equalsIgnoreCase(nombre)) {
					pos = i;
				}
			}
			if (pos == -1) {
				System.out.println("Error: producto no encontrado.");
			} else {
				double iva = precios[pos] * 0.21;
				System.out.println("El IVA (21%) de " + articulos[pos] + " es " + iva + " €");
			}
		}
	}

	
	public static void modificarPrecio(Scanner sc, String[] articulos, double[] precios, int contador) {
		if (contador == 0) {
			System.out.println("No hay productos en la tienda.");
		} else {
			System.out.print("Introduce el nombre del producto a modificar: ");
			String nombre = sc.nextLine();
			int pos = -1;
			for (int i = 0; i < contador; i++) {
				if (articulos[i].equalsIgnoreCase(nombre)) {
					pos = i;
				}
			}
			if (pos == -1) {
				System.out.println("Error: producto no encontrado.");
			} else {
				System.out.print("Introduce el nuevo precio: ");
				double nuevoPrecio = sc.nextDouble();
				sc.nextLine();
				precios[pos] = nuevoPrecio;
				System.out.println("Precio modificado correctamente.");
			}
		}
	}

	public static int eliminarProducto(Scanner sc, String[] articulos, double[] precios, int contador) {
		if (contador == 0) {
			System.out.println("No hay productos en la tienda.");
		} else {
			System.out.print("¿Cuál es el nombre del artículo que quieres eliminar? ");
			String nombre = sc.nextLine();
			int pos = -1;
			for (int i = 0; i < contador; i++) {
				if (articulos[i].equalsIgnoreCase(nombre)) {
					pos = i;
				}
			}
			if (pos == -1) {
				System.out.println("Error: producto no encontrado.");
			} else {
				System.out.print("¿Estás seguro de que quieres eliminarlo? (si/no): ");
				String confirm = sc.nextLine();
				if (confirm.equalsIgnoreCase("si")) {
					for (int i = pos; i < contador - 1; i++) {
						articulos[i] = articulos[i + 1];
						precios[i] = precios[i + 1];
					}
					contador--;
					System.out.println("Producto eliminado correctamente.");
				} else {
					System.out.println("Eliminación cancelada.");
				}
			}
		}
		return contador;
	}
}
