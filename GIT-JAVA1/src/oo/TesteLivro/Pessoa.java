package oo.TesteLivro;

public class Pessoa {

	private static int contador = 0;
	String Nome;
	private int id;
	
	  public Pessoa(String Nome) {
	        this.id = ++contador; 
	        this.Nome = Nome;
	    }
	  
	    public String getNome() {
	        return Nome;
	    }

	    public int getId() {
	        return id;
	    }

	    public String toString() {
	        return "Pessoa: " + Nome + " (ID: " + id + ")";
	    }
}
