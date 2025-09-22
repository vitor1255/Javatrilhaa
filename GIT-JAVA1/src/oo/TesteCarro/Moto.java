package oo.TesteCarro;

public class Moto extends Veiculo{
	
    int cilindrada;
    
    public Moto(String marca, String modelo, int ano, double preco, int cilindrada) {
        super(marca, modelo, ano, preco);
        this.cilindrada = cilindrada;
    }
    
    // Sobrescrevendo exibirInfo (polimorfismo)
    @Override
    void exibirInfo() {
        super.exibirInfo();
        System.out.println("Cilindrada: " + cilindrada + "cc");
    }
}
