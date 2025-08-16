package models;

public class Objeto {

	private double massa;
	private double velocidade;
	private double altura;
	private double area;
	private double coefArrasto;
	private String nome;
	
	public Objeto(String nomeObjeto, double massa, double area, double coefArrasto) {
		this.massa = massa;
		this.nome = nome;
		this.altura = altura;
		this.area = area;
		this.coefArrasto = coefArrasto;
	}
	public double getMassa() {
		return massa;
	}
	public void setMassa(double massa) {
		this.massa = massa;
	}
	public double getVelocidade() {
		return velocidade;
	}
	public void setVelocidade(double velocidade) {
		this.velocidade = velocidade;
	}
	public double getAltura() {
		return altura;
	}
	public void setAltura(double altura) {
		this.altura = altura;
	}
	public double getArea() {
		return area;
	}
	public void setArea(double area) {
		this.area = area;
	}
	public double getCoefArrasto() {
		return coefArrasto;
	}
	public void setCoefArrasto(double coefArrasto) {
		this.coefArrasto = coefArrasto;
	}
	
	
	
	
}
