package oo.TesteCarro;

import java.util.ArrayList;
import java.util.List;

public class Loja {
    private List<Veiculo> estoque;

    public Loja() {
        this.estoque = new ArrayList<>();
    }


    public void adicionarVeiculo(Veiculo v) {
        if (v != null) {
            estoque.add(v);
        }
    }


    public void listarVeiculos() {
        if (estoque.isEmpty()) {
            System.out.println("Estoque vazio.");
            return;
        }
        System.out.println("=== Veículos na Loja ===");
        for (Veiculo v : estoque) {
            v.exibirInfo();
        }
    }


    public List<Veiculo> buscarPorMarca(String marca) {
        List<Veiculo> resultados = new ArrayList<>();
        for (Veiculo v : estoque) {
            if (v.Marca != null && v.Marca.equalsIgnoreCase(marca)) {
                resultados.add(v);
            }
        }
        return resultados;
    }
}