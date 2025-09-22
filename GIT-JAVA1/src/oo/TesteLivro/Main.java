package oo.TesteLivro;

import java.util.List;

public class Main {

	public static void main(String[] args) {
		Biblioteca biblioteca = new Biblioteca();

		Livro l1 = new Livro("Clean Code", "Robert C. Martin", 2008, true);
		Livro l2 = new Livro("Effective Java", "Joshua Bloch", 2018, true);
		Livro l3 = new Livro("Java: Como Programar", "Deitel", 2016, true);
		Livro l4 = new Livro("Algoritmos", "Sedgewick", 2011, true);

		biblioteca.adicionarLivro(l1);
		biblioteca.adicionarLivro(l2);
		biblioteca.adicionarLivro(l3);
		biblioteca.adicionarLivro(l4);

		System.out.println();
		biblioteca.listarLivros();

		System.out.println();
		List<Livro> achados = biblioteca.buscarPorTitulo("java");
		System.out.println("Resultados da busca por 'java':");
		for (Livro l : achados) {
			System.out.println(" - " + l.getTitulo());
		}

		System.out.println();
		System.out.println("Livros disponíveis:");
		for (Livro l : biblioteca.listarDisponiveis()) {
			System.out.println(" - " + l.getTitulo());
		}

		System.out.println();
		Aluno aluno = new Aluno("Vitor");
		aluno.emprestarLivro(l2);
		aluno.emprestarLivro(l3);

		System.out.println();
		System.out.println("Livros disponíveis (após empréstimos):");
		for (Livro l : biblioteca.listarDisponiveis()) {
			System.out.println(" - " + l.getTitulo());
		}

		System.out.println();
		aluno.devolverLivro(l2);

		System.out.println();
		biblioteca.removerLivro(l4);

		System.out.println();
		biblioteca.listarLivros();
	}
}
