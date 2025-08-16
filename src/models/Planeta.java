package models;

public class Planeta {

	private String nome;
	private double gravidade;
	private double densidadeAtmosfera;
	
	public Planeta(String nome, double gravidade, double densidadeAtmosfera) {
		this.nome = nome;
		this.gravidade = gravidade;
		this.densidadeAtmosfera = densidadeAtmosfera;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getGravidade() {
		return gravidade;
	}

	public void setAceleracao(double gravidade) {
		this.gravidade = gravidade;
	}

	public double getDensidadeAtmosfera() {
		return densidadeAtmosfera;
	}

	public void setDensidadeAtmosfera(double densidadeAtmosfera) {
		this.densidadeAtmosfera = densidadeAtmosfera;
	}
	
	
	
	}
	

