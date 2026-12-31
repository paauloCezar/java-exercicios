package uri1001;

import java.util.Locale;
import java.util.Scanner;

public class uri1013 {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		int maiorAB = (a + b + Math.abs(a - b)) / 2;
		int maiorC = (c + maiorAB + Math.abs(c - maiorAB)) / 2;
		
		System.out.println(maiorC + " eh o maior");
		
		sc.close();
	}

}
