package CleanCode;

import java.util.Scanner;

public class EX1 {
	public static void main(String[] args) {
		double a;
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("informe um valor: ");
		a = ler.nextDouble();
		
		if (a % 5 == 0) {
			System.out.println("o numero " + a + " é multiplo de 5");
		}
		ler.close();
	}
}