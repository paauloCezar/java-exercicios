package uri1001;

import java.util.Locale;
import java.util.Scanner;

public class uri1061 {

	public static void main(String[] args) {
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		String dia = sc.next();
		int diaComeco = sc.nextInt();
		int horasComeco = sc.nextInt();
		String sep1 = sc.next();
		int minutosComeco = sc.nextInt();
		String sep2 = sc.next();
		int segundosComeco = sc.nextInt();
		
		String dia1 = sc.next();
		int diaFim = sc.nextInt();
		int horasFim = sc.nextInt();
		String sep3 = sc.next();
		int minutosFim = sc.nextInt();
		String sep4 = sc.next();
		int segundosFim = sc.nextInt();
		
		int totalComeco = diaComeco * 86400 + horasComeco * 3600 + minutosComeco * 60 + segundosComeco;
		int totalFim = diaFim * 86400 + horasFim * 3600 + minutosFim * 60 + segundosFim;		
		int N = totalFim - totalComeco;
		
		int diaDuracao = N / 86400;
		int restoDia = N % 86400;
		int horas = restoDia / 3600;
		int restoHoras = restoDia % 3600;
		int minutos = restoHoras / 60;
		int restoMinutos = restoHoras % 60;
		
		System.out.println(diaDuracao + " dia(s)");
		System.out.println(horas + " hora(s)");
		System.out.println(minutos + " minuto(s)");
		System.out.println(restoMinutos + " segundo(s)");
		
		sc.close();
	}

}
