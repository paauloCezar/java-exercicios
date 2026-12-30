package curso_programacao;

import java.util.Locale;
import java.util.Scanner;

public class area_retangulo {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		double x = sc.nextDouble();
		double y = sc.nextDouble();
		double area = x * y;
		double perimetro = x * 2 + y * 2;
		double diagonal = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
		
		System.out.printf("AREA = %.4f%n", area);
		System.out.printf("PERIMETRO = %.4f%n", perimetro);
		System.out.printf("DIAGONAL = %.4f%n", diagonal);
		
		sc.close();
	}

}
