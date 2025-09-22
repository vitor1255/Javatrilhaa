package fund;

public class Ex_1 {
	
	public static void main(String[] args) {
        double C, K, F, Re, Ra;
        
		 C = 17;
		 Re = C * 0.8;
		 Ra = C * 1.8 + 32 + 459.67;
		 F =  C * 1.8 + 32;
		 K = C + 273.15;
		
		System.out.println("O valor de Fahrenheit é " + F+ " ºF.");
		System.out.println("O valor de Celsius é " + C + " ºC.");
		System.out.println("O valor de Réaumur é " + Re+ " ºRe.");
		System.out.println("O valor de Rankine é " + Ra+ " ºRa.");
		System.out.println("O valor de Kelvin é " + K+ " ºK.");
	}

}
