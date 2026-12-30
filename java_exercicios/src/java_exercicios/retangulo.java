package java_exercicios;

import java.util.Locale;
import java.util.Scanner;

public class retangulo {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Base do retangulo: ");
		double b = sc.nextDouble();
		System.out.print("Altura do retangulo: ");
		double h = sc.nextDouble();
		
		double a = b * h;
		double p = 2 * (b + h);
		double d = Math.sqrt(Math.pow(b, 2.0) + Math.pow(h, 2.0));
		
		System.out.println("AREA = " + String.format("%.4f", a));
		System.out.println("PERIMETRO = " + String.format("%.4f", p));
		System.out.println("DIAGONAL = " + String.format("%.4f", d));
		
		sc.close();
	}

}
