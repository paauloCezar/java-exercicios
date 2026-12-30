package uri1001;

import java.util.Locale;
import java.util.Scanner;

public class uri1016 {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int X = sc.nextInt();
		int Y = X * 2;
		
		System.out.println(Y + " minutos");
		
		sc.close();
	}

}
