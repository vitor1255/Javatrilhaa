package oo.TesteLivro;

import java.util.ArrayList;
import java.util.List;

public class Aluno extends Pessoa{
	private List<Livro> livrosEmprestados;
    private static final int LIMITE = 3; // máximo de livros

    public Aluno(String nome) {
        super(nome);
        this.livrosEmprestados = new ArrayList<>();
    }

    // Método para emprestar livro
    public boolean emprestarLivro(Livro l) {
        if (livrosEmprestados.size() >= LIMITE) {
            System.out.println("❌ " + getNome() + " já atingiu o limite de " + LIMITE + " livros.");
            return false;
        }
        if (!l.isDisponivel()) {
            System.out.println("❌ O livro '" + l.getTitulo() + "' não está disponível.");
            return false;
        }
        l.emprestar(); // marca o livro como emprestado
        livrosEmprestados.add(l);
        System.out.println("✅ " + getNome() + " emprestou o livro: " + l.getTitulo());
        return true;
    }

    // Método para devolver livro
    public boolean devolverLivro(Livro l) {
        if (livrosEmprestados.contains(l)) {
            l.devolver();
            livrosEmprestados.remove(l);
            System.out.println("🔄 " + getNome() + " devolveu o livro: " + l.getTitulo());
            return true;
        } else {
            System.out.println("❌ " + getNome() + " não possui esse livro para devolver.");
            return false;
        }
    }

    // Mostrar os livros que o aluno possui
    public void listarLivrosEmprestados() {
        System.out.println("📚 Livros de " + getNome() + ":");
        if (livrosEmprestados.isEmpty()) {
            System.out.println("   Nenhum livro emprestado.");
        } else {
            for (Livro l : livrosEmprestados) {
                System.out.println("   - " + l.getTitulo());
            }
        }
    }
}
