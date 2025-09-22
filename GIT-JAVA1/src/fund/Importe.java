package fund;

import java.util.Scanner;

public class Importe {
	public static void main(String[] args) {
		Scanner entrada = new Scanner (System.in);
		System.out.print("Digite: ");
		String nome = entrada.nextLine();
		
		System.out.printf("%s", nome);
		
		entrada.close();
	}
}
