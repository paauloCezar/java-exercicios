package uri1001;

import java.util.Locale;
import java.util.Scanner;

public class uri1011 {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int raio = sc.nextInt();
		double pi = 3.14159;
		double volume = (4.0/3) * pi * Math.pow(raio, 3);
		
		System.out.println(String.format("VOLUME = %.3f", volume));
		
		sc.close();
	}

}
