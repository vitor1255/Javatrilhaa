package oo.TesteLivro;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

	private List<Livro> estoque;

	public Biblioteca() {
		this.estoque = new ArrayList<>();
	}

	public void adicionarLivro(Livro l) {
		if (l != null) {
			estoque.add(l);
			System.out.println("Livro adicionado: " + l.getTitulo());
		}
	}

	public boolean removerLivro(Livro l) {
		if (l == null)
			return false;
		boolean removed = estoque.remove(l);
		if (removed) {
			System.out.println("Livro removido: " + l.getTitulo());
		} else {
			System.out.println("Livro não encontrado no estoque: " + l.getTitulo());
		}
		return removed;
	}

	public void listarLivros() {
		if (estoque.isEmpty()) {
			System.out.println("Estoque vazio.");
			return;
		}
		System.out.println("=== Todos os livros da Biblioteca ===");
		for (Livro l : estoque) {
			System.out.println(l.getTitulo());
		}
	}

	public List<Livro> buscarPorTitulo(String titulo) {
		List<Livro> resultados = new ArrayList<>();
		if (titulo == null || titulo.trim().isEmpty())
			return resultados;
		String termo = titulo.toLowerCase();
		for (Livro l : estoque) {
			if (l.getTitulo() != null && l.getTitulo().toLowerCase().contains(termo)) {
				resultados.add(l);
			}
		}
		return resultados;
	}

	public List<Livro> listarDisponiveis() {
		List<Livro> disponiveis = new ArrayList<>();
		for (Livro l : estoque) {
			if (l.isDisponivel()) {
				disponiveis.add(l);
			}
		}
		return disponiveis;
	}

	public List<Livro> buscarPorAutor(String autor) {
		List<Livro> resultados = new ArrayList<>();
		if (autor == null || autor.trim().isEmpty())
			return resultados;
		String termo = autor.toLowerCase();
		for (Livro l : estoque) {
			if (l.getAutor() != null && l.getAutor().toLowerCase().contains(termo)) {
				resultados.add(l);
			}
		}
		return resultados;
	}

	public List<Livro> getEstoque() {
		return this.estoque;
	}
}
