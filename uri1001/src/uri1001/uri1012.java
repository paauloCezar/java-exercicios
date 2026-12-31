package uri1001;

import java.util.Locale;
import java.util.Scanner;

public class uri1012 {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		double A = sc.nextDouble();
		double B = sc.nextDouble();
		double C = sc.nextDouble();
		double triangulo = A * C / 2;
		double circulo = 3.14159 * Math.pow(C, 2);
		double trapezio = (A + B) * C / 2;
		double quadrado = Math.pow(B, 2);
		double retangulo = A * B;
		
		System.out.println(String.format("TRIANGULO: %.3f", triangulo));
		System.out.println(String.format("CIRCULO: %.3f", circulo));
		System.out.println(String.format("TRAPEZIO: %.3f", trapezio));
		System.out.println(String.format("QUADRADO: %.3f", quadrado));
		System.out.println(String.format("RETANGULO: %.3f", retangulo));
			
		sc.close();
	}

}
