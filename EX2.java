package CleanCode;

import java.util.Scanner;

public class EX2 {
	public static void main(String[] args) {
		
		int senhaMestre, senhaTentativa;
		double n1, n2, soma;
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("cadastre uma senha ( apenas numeros ): ");
		senhaMestre = ler.nextInt();
		
		System.out.println("digite um numero: ");
		n1 = ler.nextDouble();
		System.out.println("digite outro numero: ");
		n2 = ler.nextDouble();
		
		System.out.println("digite a senha para desbloquear a soma: ");
		senhaTentativa = ler.nextInt();
		
		soma = n1 + n2;
		
		if (senhaTentativa == senhaMestre) {
			System.out.println("a soma é: " + soma);
		}
		ler.close();
	}
}