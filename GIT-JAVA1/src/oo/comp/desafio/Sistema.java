package oo.comp.desafio;

public class Sistema {

	public static void main(String[] args) {
		
		
		Compra compra1 = new Compra();
		compra1.adicionarItem("Caneta", 2.99, 3);
		compra1.adicionarItem(new Produto("Caderno", 10),3);
		
		Compra compra2 = new Compra();
		compra2.adicionarItem("Livros", 20.65, 25);
		compra2.adicionarItem(new Produto("Lápis", 2), 30);
		
		Cliente cliente = new Cliente("João Ze");
		cliente.adicionarCompra(compra1);
		cliente.adicionarCompra(compra2);
		
		System.out.println(cliente.obterValorTotal());
	}
}
