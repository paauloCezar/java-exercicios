package java_exercicios;

import java.util.Locale;
import java.util.Scanner;

public class soma_impares {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite dois numeros:");
		int x = sc.nextInt();
		int y = sc.nextInt();
		
		int troca, soma;
		
		if (x > y) {
			troca = x;
			x = y;
			y = troca;
		}
		
		soma = 0;
		for (int i = x+1; i < y; i++) {
			if (i % 2 != 0) {
				soma = soma + i;
			}
		}
		
		System.out.print("SOMA DOS IMPARES = " + soma);

		sc.close();
	}

}
