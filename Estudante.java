package relacoesEntreClasses;

public class Estudante {
	private String nome;
	private Universidade universidade;

	public Estudante(String nome, Universidade universidad) {
		this.nome = nome;
		this.universidade = universidade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
}
