package models;

public class Simulacao {
	
	private Objeto objeto;
	private Planeta planeta;
	private double tempo;
	private boolean resistenciaDoAr;
	
	public Simulacao (Objeto objeto, Planeta planeta, boolean resistenciaDoAr) {
		this.objeto = objeto;
		this.planeta = planeta;
		this.resistenciaDoAr = resistenciaDoAr;
		this.tempo = 0;
	}
	
	public void atualizar(double deltaT) {
		double g = planeta.getGravidade();
		double densidadeDaAtmosfera = planeta.getDensidadeAtmosfera();
		double aceleracao;
		
		if (resistenciaDoAr) {
			double forcaDeArrasto = 0.5 * densidadeDaAtmosfera * objeto.getCoefArrasto()
					* objeto.getArea()*Math.pow(objeto.getVelocidade(), 2);
			double direcao = objeto.getVelocidade() >= 0 ? -1 : 1;
			aceleracao = g + (direcao * forcaDeArrasto / objeto.getMassa());
		} else {
			aceleracao = g;
		}
		
		// Atualiza velocidade e posição
		double novaVelocidade = objeto.getVelocidade() + aceleracao * deltaT;
		double novaAltura = objeto.getAltura() + novaVelocidade * deltaT;
		
		objeto.setVelocidade(novaVelocidade);
		objeto.setAltura(novaAltura);
		tempo += deltaT;
		
	}
	
	public double getTempo() {
		return tempo;
		
	}
	
	
}
