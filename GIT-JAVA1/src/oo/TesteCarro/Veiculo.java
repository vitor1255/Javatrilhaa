package oo.TesteCarro;

public class Veiculo {
	
	String Marca;
	String Modelo;
	int Ano;
	double preco;
	
	 public Veiculo(String marca, String modelo, int ano, double preco) {
	        this.Marca = marca;
	        this.Modelo = modelo;
	        this.Ano = ano;
	        this.preco = preco;
	    }
	    void exibirInfo() {
	        System.out.println("Marca: " + Marca);
	        System.out.println("Modelo: " + Modelo);
	        System.out.println("Ano: " + Ano);
	        System.out.println("Preço: R$ " + preco);
	    }
	    
	    
	    void aplicarDesconto(double percentual) {
	        preco -= preco * (percentual / 100);
	    }
	}

