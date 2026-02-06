package entity;

public class Aluno {
	private String nome;
	private double primeiraNota;
	private double segundaNota;

	// Construtor
	public Aluno(String nome, double primeiraNota, double segundaNota) {
		this.nome = nome;
		this.primeiraNota = primeiraNota;
		this.segundaNota = segundaNota;
	}

	// Métodos
	public double media() {
		return (primeiraNota + segundaNota) / 2;
	}

	public boolean isApproved() {
		return media() >= 6;
	}

	public String toString() {
		return "Nome: " + nome 
				+ " | Primeira Nota: " + primeiraNota 
				+ " | Segunda Nota: " + segundaNota
				+ " | Média: " + media()
				+ " | Status: " + (isApproved() ? "APROVADO" : "REPROVADO");
	}

	// Getters e Setters
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getPrimeiraNota() {
		return primeiraNota;
	}

	public void setPrimeiraNota(double primeiraNota) {
		this.primeiraNota = primeiraNota;
	}

	public double getSegundaNota() {
		return segundaNota;
	}

	public void setSegundaNota(double segundaNota) {
		this.segundaNota = segundaNota;
	}
}
