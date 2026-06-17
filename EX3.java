package CleanCode;

import java.util.Scanner;

public class EX3 {
	public static void main(String[] args) {
		int a[] = new int[2];
		int b[] = new int[2];
		int ab[] = new int[4];
		
		Scanner ler = new Scanner(System.in);
		
		for (int i = 0; i < 2; i++) {
			System.out.println("informe o " + (i+1) + "° valor: ");
			a[i] = ler.nextInt();
		}
		for (int i = 0; i < 2; i++) {
			System.out.println("informe o " + (i+1) + "° valor: ");
			b[i] = ler.nextInt();
		}
		for (int i = 0; i < 2; i++) {
			ab[i] = a[i];
			ab[i+2] = b[i];
		}
		for (int i = 0; i < 4; i++) {
			System.out.println("informe o " + (i+1) + "° valor : " + ab[i]);
		}
		ler.close();
	}
}