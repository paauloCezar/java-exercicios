package uri1001;

import java.util.Locale;
import java.util.Scanner;

public class uri1020 {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		int idade = sc.nextInt();
		int anos = idade / 365;
		int restoAnos = idade % 365;
		int meses = restoAnos / 30;
		int restoMeses = restoAnos % 30;
		int dias = restoMeses % 30;
		
		System.out.println(anos + " ano(s)");
		System.out.println(meses + " mes(es)");
		System.out.println(dias + " dia(s)");
		
		sc.close();
	}

}
