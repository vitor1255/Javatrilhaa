package oo.TesteCarro;

public class Carro extends Veiculo{
	
    int numeroDePortas;
    
    public Carro(String marca, String modelo, int ano, double preco, int numeroDePortas) {
        super(marca, modelo, ano, preco);
        this.numeroDePortas = numeroDePortas;
    }
    
    @Override
    void exibirInfo() {
        super.exibirInfo();
        System.out.println("Número de portas: " + numeroDePortas);
    }
}