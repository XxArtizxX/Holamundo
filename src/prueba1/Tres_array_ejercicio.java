package prueba1;

public class Tres_array_ejercicio {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
        String[] arrMeses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo"};
        int[] arrLitros = {123, 333, 180, 211, 90};
        int posMax = 0;
        int maxLitros = arrLitros[0];
        
        System.out.println("Litros de lluvia por mes:");
        for (int i = 0; i < arrMeses.length; i++) {
            System.out.println(arrMeses[i] + " → " + arrLitros[i] + " litros");
        }

        for (int i = 1; i < arrLitros.length; i++) {
            if (arrLitros[i] > maxLitros) {
                maxLitros = arrLitros[i];
                posMax = i; 
            }
        }
        
        System.out.println("\nEl mes más lluvioso fue " + arrMeses[posMax] +
                           " con " + maxLitros + " litros.");
    }
}

