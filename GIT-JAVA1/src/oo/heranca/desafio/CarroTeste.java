package oo.heranca.desafio;

public class CarroTeste {
	
	public static void main(String[] args) {
		
		Carro c1 = new Civic();
		
		c1.acelerar();
		c1.acelerar();
		c1.acelerar();
		c1.acelerar();
		c1.frear();
		
		System.out.println(c1);
		
		Carro c2 = new Ferrari();
		
		c2.acelerar();
		c2.acelerar();
		c2.acelerar();
		c2.acelerar();
		c2.frear();
		
		System.out.println(c2);
	}

}
