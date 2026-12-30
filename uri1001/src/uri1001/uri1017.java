package uri1001;

import java.util.Locale;
import java.util.Scanner;

public class uri1017 {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int tempo = sc.nextInt();
		int velocidadeMedia = sc.nextInt();
		double litros = (double)tempo * velocidadeMedia / 12;
		
		System.out.println(String.format("%.3f", litros));
		
		sc.close();
	}

}
