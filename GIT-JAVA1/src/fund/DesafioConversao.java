package fund;

import java.util.Scanner;

public class DesafioConversao {

	public static void main(String[] args) {
		
		Scanner entrada = new Scanner (System.in);
		
		System.out.print("Valor Primeiro Salario: ");
		String s1 = entrada.next().replace(",", ".");
		
		System.out.print("Valor Segundo Salario: ");
		String s2 = entrada.next().replace(",", ".");
		
		System.out.print("Valor Terceiro Salario: ");
		String s3 = entrada.next().replace(",", ".");
		
		double v1 = Double.parseDouble(s1);
		double v2 = Double.parseDouble(s2);
		double v3 = Double.parseDouble(s3);
		
		double media = (v1 + v2 + v3)/3;
		
		System.out.println("A média é: " + media);
		
		
		entrada.close();
		
	}
}
