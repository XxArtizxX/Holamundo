package prueba1;
import java.util.Scanner;
public class Eje_6 {
   public static void main(String[] args) {
       // TODO Auto-generated method stub
      
       Scanner teclado = new Scanner(System.in);
       double sueldo, gasto1, gasto2, gasto3, exceso, total;
       int diasTrabajados, trabajosRealizados, Ntrabajadores;
       total = 0;
       System.out.println("Introduce el numero de trabajadores:" );
       Ntrabajadores = teclado.nextInt();
       while (Ntrabajadores < 0) {
           System.out.println("No se permiten valores negativos. Vuelve a intentarlo:");
           Ntrabajadores = teclado.nextInt();
       }
       do {
           gasto1 = 0;
           gasto2 = 0;
           gasto3 = 0;
           System.out.println("Ahora indique el numero de dias trabajados:" );
           diasTrabajados = teclado.nextInt();
           while (Ntrabajadores < 0) {
               System.out.println("No se permiten valores negativos. Vuelve a intentarlo:");
               Ntrabajadores = teclado.nextInt();
           }
           while (diasTrabajados < 0) {
               System.out.println("No se permiten valores negativos. Vuelve a intentarlo:");
               diasTrabajados = teclado.nextInt();
           }
           System.out.println("******************" );
           System.out.println("¿Cuantas tareas has realizado al dia?" );
           trabajosRealizados = teclado.nextInt();
           while (trabajosRealizados < 0) {
               System.out.println(" No se permiten valores negativos. Vuelve a intentarlo:");
               trabajosRealizados = teclado.nextInt();
           }
           System.out.println("***************** >> CALCULANDO EL SUELDO...<< **********************");
           sueldo = (12.50 * trabajosRealizados * diasTrabajados);
           exceso = (sueldo * 7);
           if (trabajosRealizados > 10)
           {
              
             if (sueldo < exceso ) {
              
               gasto2 = sueldo;
               System.out.print("Este es el sueldo: "+gasto2);
               Ntrabajadores --;
              
             } else {
              
               trabajosRealizados = trabajosRealizados - 10;
               gasto3 = 125 + (trabajosRealizados) * (13.75);
               System.out.print("Este es el sueldo: "+gasto3); 
               Ntrabajadores --;
              
             }
          
           } else {
              
               gasto1 = 12.50 * trabajosRealizados * diasTrabajados;
               System.out.print("Este es el sueldo: ");
               System.out.println (gasto1);
               Ntrabajadores --;
          
           }
          
           total = total + gasto1 + gasto2 + gasto3;
          
       } while (Ntrabajadores != 0);
      
       System.out.println("El costo total para la empresa es de " + total);
       teclado.close();
  
   }
}
