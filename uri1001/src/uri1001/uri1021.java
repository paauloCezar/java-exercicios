package uri1001;

import java.util.Locale;
import java.util.Scanner;

public class uri1021 {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		double N = sc.nextDouble();
		
		double nota100 = N / 100;
		double resto100 = N % 100;
		double nota50 = resto100 / 50;
		double resto50 = resto100 % 50;
		double nota20 = resto50 / 20;
		double resto20 = resto50 % 20;
		double nota10 = resto20 / 10;
		double resto10 = resto20 % 10;
		double nota5 = resto10 / 5;
		double resto5 = resto10 % 5;
		double nota2 = resto5 / 2;
		double resto2 = resto5 % 2;
		double nota1 = resto2 / 1;
		double resto1 = resto2 % 1;
		
		double moeda1 = resto2 / 1;
		double restoMoeda1 = resto2 % 1;
		double moeda050 = restoMoeda1 / 0.50;
		double restoMoeda2 = restoMoeda1 % 0.50;
		double moeda025 = restoMoeda2 / 0.25;
		double restoMoeda3 = restoMoeda2 % 0.25;
		double moeda010 = restoMoeda3 / 0.10;
		double restoMoeda4 = restoMoeda3 % 0.10;
		double moeda005 = restoMoeda4 / 0.05;
		double restoMoeda5 = restoMoeda4 % 0.05;
		double moeda001 = restoMoeda5 / 0.01;

		System.out.println("NOTAS:");
		System.out.println((int)nota100 + " nota(s) de R$ 100.00");
		System.out.println((int)nota50 + " nota(s) de R$ 50.00");
		System.out.println((int)nota20 + " nota(s) de R$ 20.00");
		System.out.println((int)nota10 + " nota(s) de R$ 10.00");
		System.out.println((int)nota5 + " nota(s) de R$ 5.00");
		System.out.println((int)nota2 + " nota(s) de R$ 2.00");
		System.out.println("MOEDAS:");
		System.out.println((int)moeda1 + " moeda(s) de R$ 1.00");
		System.out.println((int)moeda050 + " moeda(s) de R$ 0.50");
		System.out.println((int)moeda025 + " moeda(s) de R$ 0.25");
		System.out.println((int)moeda010 + " moeda(s) de R$ 0.10");
		System.out.println((int)moeda005 + " moeda(s) de R$ 0.05");
		System.out.println((int)moeda001 + " moeda(s) de R$ 0.01");
	
		sc.close();
	}

}
