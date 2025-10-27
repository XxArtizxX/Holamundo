package prueba1;
import java.util.Scanner;
public class Gestionar_notas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		int nombre;
		int apellido;
		double notaExam1,notaExam2,notaExam3;
		double notaUltExam;
		double notaUltTrabajo;
		
		System.out.println("introduce la nota del primer examen: ");
		notaExam1=teclado.nextInt();
		
		while(notaExam1<0||notaExam1>10) {
			System.out.println("el numero debe ser positivo");
			System.out.println("introduce la notaExam1");
			notaExam1=teclado.nextDouble();
		}
			System.out.println("introduce la nota del segundo examen: ");
			notaExam2=teclado.nextDouble();
			
		while(notaExam2<0||notaExam2>10) {
			System.out.println("el numero debe ser positivo");
			System.out.println("introduce la notaExam2");
			notaExam2=teclado.nextDouble();
			
		}
		System.out.println("introduce la nota del tercer examen: ");
		notaExam3=teclado.nextDouble();
		
		while(notaExam3<0||notaExam3>10) {
			System.out.println("el numero debe ser positivo");
			System.out.println("introduce la notaExam3");
			notaExam3=teclado.nextDouble();
			
		}
		
		System.out.println("la nota media de los tres examenes es"+((notaExam1+notaExam2+notaExam3)/3)*0.55  );
		
		System.out.println("introduce la nota del notaUltExam: ");
		notaUltExam=teclado.nextDouble();
		while(notaUltExam<0||notaUltExam>10) {
			System.out.println("el numero debe ser positivo");
			System.out.println("introduce la notaultexam");
			notaUltExam=teclado.nextDouble();
			
		System.out.println();
		}
		
		
		
	}

	

}
