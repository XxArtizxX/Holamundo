package prueba1;
import java.util.Scanner;
public class For_EJE6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner (System.in);
		double nota, media=0, notaA=0;

		for (int i=0;i<3;i++) {
			System.out.print("Introduce la nota del examen "+(i+1)+": ");
			nota=sc.nextDouble();
			while (nota<0||nota>10) {
				if (nota<0) {
					System.out.print("ERROR! La nota no puede ser negativa\nIntroduce la nota del examen "+(i+1)+": ");
					nota=sc.nextDouble();
				} else if (nota>10) {
					System.out.print("ERROR! La nota no puede ser superior a 10\nIntroduce la nota del examen "+(i+1)+": ");
					nota=sc.nextDouble();
				}
			}
			media=media+nota;
			if (nota>=5) {
				notaA++;
			}
		}
		System.out.println("Asignatiras aprobadas: "+notaA+"\nAsignaturas suspendidas: "+(3-notaA)+"\nMedia de las notas: "+media/3);
		sc.close();
	}
}