package prueba1;

public class Holamundo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String[] nombres = {"Jon", "Sara", "Ander", "Marta", "Jone", "Mikel"};
        int[] edades = {18, 20, 26, 21, 17, 24};

        
        int edadMenor = edades[0];
        int edadMayor = edades[0];
        int posMenor = 0;
        int posMayor = 0;

        for (int i = 1; i < edades.length; i++) {
            if (edades[i] < edadMenor) {
                edadMenor = edades[i];
                posMenor = i; 
            }
            if (edades[i] > edadMayor) {
                edadMayor = edades[i];
                posMayor = i; 
            }
        }

        
        System.out.println("Alumno más joven: " + nombres[posMenor] +
                           " (" + edadMenor + " años)");
        System.out.println("Alumno mayor: " + nombres[posMayor] +
                           " (" + edadMayor + " años)");
        System.out.println("gracias por usar el programa");
        
    }
}