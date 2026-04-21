package projeto;

import java.util.Scanner;

public class MinhaClasse {
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int valor = 0;

		System.out.print("Digite um valor: ");
		valor = teclado.nextInt();
		System.out.println("O valor que você digitou é: " + valor);
		teclado.close();
	}
}
