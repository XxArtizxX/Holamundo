package prueba1;
import java.util.Scanner;
public class Eje_2 {
	   public static void main(String[] args) {
	       Scanner teclado = new Scanner(System.in);


	       int propietariosConPeligrosas = 0, totalMascotas = 0, numMascotas,
	           contPitbull = 0, contStaffordshire = 0, contAmericanStaff = 0,
	           contRottweiler = 0, contGranDanes = 0,
	           contBengali = 0, contSavannah = 0, contCaracal = 0, contJungla = 0;
	       String continuar, dni, chip, tipo, raza;
	       boolean tienePeligrosa = false;
	       do {
	           System.out.print("Introduce el DNI del propietario: ");
	           dni = teclado.next();
	           System.out.print("¿Cuántas mascotas tiene este propietario? ");
	           numMascotas = teclado.nextInt();
	           tienePeligrosa = false;
	           // reiniciar por propietario 
	           for (int i = 1; i <= numMascotas; i++) {
	               System.out.println("---- Mascota " + i + " ----");
	               System.out.print("Número de chip: ");
	               chip = teclado.next();
	               System.out.print("Tipo de animal (perro o gato): ");
	               tipo = teclado.next();
	               while (!tipo.equalsIgnoreCase("perro") && !tipo.equalsIgnoreCase("gato")) {
	                   System.out.println("Tipo no válido, introduzca 'perro' o 'gato':");
	                   tipo = teclado.next();
	               }
	               System.out.print("Raza (sin espacios, usa guiones si es necesario): ");
	               raza = teclado.next();
	               // Bucle que valida que la raza corresponde al tipo
	               while ( (tipo.equalsIgnoreCase("perro") &&
	                        !raza.equalsIgnoreCase("pitbull-terrier") &&
	                        !raza.equalsIgnoreCase("staffordshire-bull-terrier") &&
	                        !raza.equalsIgnoreCase("american-staffordshire-terrier") &&
	                        !raza.equalsIgnoreCase("rottweiler") &&
	                        !raza.equalsIgnoreCase("gran-danes")) ||
	                       (tipo.equalsIgnoreCase("gato") &&
	                        !raza.equalsIgnoreCase("bengali") &&
	                        !raza.equalsIgnoreCase("savannah") &&
	                        !raza.equalsIgnoreCase("caracal") &&
	                        !raza.equalsIgnoreCase("jungla")) )
	               {
	                   System.out.println("Error: esa raza no corresponde al tipo seleccionado. Inténtalo de nuevo.");
	                   System.out.print("Raza (sin espacios, usa guiones si es necesario): ");
	                   raza = teclado.next();
	               }
	               // Sumamos el contador correspondiente
	               if (tipo.equalsIgnoreCase("perro")) {
	            	    switch (raza.toLowerCase()) {
	            	        case "pitbull-terrier":
	            	            contPitbull++;
	            	            break;
	            	        case "staffordshire-bull-terrier":
	            	            contStaffordshire++;
	            	            break;
	            	        case "american-staffordshire-terrier":
	            	            contAmericanStaff++;
	            	            break;
	            	        case "rottweiler":
	            	            contRottweiler++;
	            	            break;
	            	        case "gran-danes":
	            	            contGranDanes++;
	            	            break;
	            	    }
	            	} else { // gato
	            	    switch (raza.toLowerCase()) {
	            	        case "bengali":
	            	            contBengali++;
	            	            break;
	            	        case "savannah":
	            	            contSavannah++;
	            	            break;
	            	        case "caracal":
	            	            contCaracal++;
	            	            break;
	            	        case "jungla":
	            	            contJungla++;
	            	            break;
	            	    }
	            	}
	               tienePeligrosa = true; // todas las razas listadas se consideran peligrosas
	               totalMascotas++;
	               System.out.println("Registrada: " + tipo + " (" + raza + ") chip=" + chip + " [Peligrosa]");
	           }
	           if (tienePeligrosa) {
	               propietariosConPeligrosas++;
	           }
	           System.out.print("¿Desea registrar otro propietario? (s/n): ");
	           continuar = teclado.next();
	       } while (continuar.equalsIgnoreCase("s"));
	       // Resultados finales
	       System.out.println("\n===== RESULTADOS =====");
	       System.out.println("Número de propietarios con al menos una mascota peligrosa: " + propietariosConPeligrosas);
	       System.out.println("Número total de mascotas registradas: " + totalMascotas);
	       // Conteo de razas (solo si > 0)
	       System.out.println("\n--- Conteo de razas peligrosas ---");
	       if (contPitbull > 0) System.out.println("Pitbull Terrier = " + contPitbull);
	       if (contStaffordshire > 0) System.out.println("Staffordshire Bull Terrier = " + contStaffordshire);
	       if (contAmericanStaff > 0) System.out.println("American Staffordshire Terrier = " + contAmericanStaff);
	       if (contRottweiler > 0) System.out.println("Rottweiler = " + contRottweiler);
	       if (contGranDanes > 0) System.out.println("Gran Danés = " + contGranDanes);
	       if (contBengali > 0) System.out.println("Bengali = " + contBengali);
	       if (contSavannah > 0) System.out.println("Savannah = " + contSavannah);
	       if (contCaracal > 0) System.out.println("Caracal = " + contCaracal);
	       if (contJungla > 0) System.out.println("Jungla = " + contJungla);
	       teclado.close();
	   }
	}
