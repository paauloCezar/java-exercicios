package curso_programacao;

import java.util.Locale; //biblioteca do Locale

public class exemplo1 {

	public static void main(String[] args) {

		Locale.setDefault(Locale.US); //garante que o separador seja o . não a ,
		
		int idade; //numero inteiro
		double salario, altura; //numero de ponto flutuante
		char genero; //um caractere
		String nome; //palavra
		
		idade = 30; //atribuição da idade, = simbolo de atribuição
		salario = 5800.5;
		altura = 1.72;
		genero = 'F'; //char colocar em aspas simples
		nome = "Maria Silva"; //string colocar em aspas duplas
		
		System.out.println("IDADE = " + idade); //+ representa a concatenação de strings
		System.out.println("SALARIO = " + String.format("%.2f", salario)); //System.out.println(); printa o conteudo na tela, sysout crtl + espaço, atalho para escrever mais rápido
		System.out.println("ALTURA = " + String.format("%.2f", altura)); //"%.2f" - placeholder de formatação, 2 casas decimais e f formatando um número double
		System.out.println("GENERO = " + genero);
		System.out.println("NOME = " + nome);
	}

}
