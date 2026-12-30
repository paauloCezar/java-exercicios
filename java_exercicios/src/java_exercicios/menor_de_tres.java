package java_exercicios;

import java.util.Locale;
import java.util.Scanner;

public class menor_de_tres {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.print("Primeiro valor: ");
		int x = sc.nextInt();
		System.out.print("Segundo valor: ");
		int y = sc.nextInt();
		System.out.print("Terceiro valor: ");
		int z = sc.nextInt();
		
		int menorValor;
		
		if (x < y && x < z) {
			menorValor = x;
		}
		else if (y < z) {
			menorValor = y;
		} 
		else {
			menorValor = z;
		}
		
		System.out.print("MENOR = " + menorValor);
		
		sc.close();
	}

}
