package oo.TesteLivro;

public class Livro {

	String Titulo;
	String Autor;
	int Ano;
	private boolean Disponivel = true;
	
	public Livro (String titulo,String autor,int ano,boolean disponivel) {
		this.Titulo = titulo;
		this.Autor = autor;
		this.Ano = ano;
		this.Disponivel = disponivel;
	}
	void emprestar() {
		if (Disponivel) {
			Disponivel = false;
			System.out.println("Livro Emprestado com sucesso!");
		} else {
			System.out.println("Livro sem estoque!");
		}
	}
	
	void devolver() {
		if(!Disponivel) {
			Disponivel = true;
			System.out.println("Livro devolvido com sucesso!");
		}
	}
	public String getTitulo() {
		return Titulo;
	}
	public void setTitulo(String titulo) {
		Titulo = titulo;
	}
	public String getAutor() {
		return Autor;
	}
	public void setAutor(String autor) {
		Autor = autor;
	}
	public int getAno() {
		return Ano;
	}
	public void setAno(int ano) {
		Ano = ano;
	}
	public boolean isDisponivel() {
		return Disponivel;
	}
	public void setDisponivel(boolean disponivel) {
		Disponivel = disponivel;
	}
	
	
	
}
