package oo.TesteCarro;

public class LojaTeste {
    public static void main(String[] args) {

        Loja loja = new Loja();

        Carro carro1 = new Carro("Toyota", "Corolla", 2020, 100000, 4);
        Carro carro2 = new Carro("Volkswagen", "Golf", 2019, 85000, 4);
        Moto moto1 = new Moto("Honda", "CB500", 2022, 40000, 500);
        Moto moto2 = new Moto("Yamaha", "MT-07", 2021, 35000, 700);


        System.out.println("Aplicando desconto de 10% no Golf...");
        carro2.aplicarDesconto(10); 


        loja.adicionarVeiculo(carro1);
        loja.adicionarVeiculo(carro2);
        loja.adicionarVeiculo(moto1);
        loja.adicionarVeiculo(moto2);


        loja.listarVeiculos();


        System.out.println("\nBusca por marca 'Honda':");
        for (Veiculo v : loja.buscarPorMarca("Honda")) {
            v.exibirInfo();
        }
    }
}