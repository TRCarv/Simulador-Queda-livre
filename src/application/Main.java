package application;

import java.util.Locale;
import java.util.Scanner;


import models.Objeto;
import models.Planeta;
import models.Simulacao;

public class Main {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		
		// Criação de alguns planetas
		
		Planeta terra = new Planeta("Terra", - 9.81, 1.225);
		Planeta lua = new Planeta("Lua", - 1.62, 0.0);
		Planeta marte = new Planeta("Marte", - 3.71, 0.020);
		
		Planeta [] planetas = {terra, lua, marte};
		
		// Escolhendo o planeta
		
		System.out.println("Escolha o planeta para a Simulação");
		
		for (int i = 0; i < planetas.length; i++) {
			System.out.printf("[%d] %s (g = %.2f m/s², densidade do ar = %3f kg/m³)%n",
					i, planetas[i].getNome(), planetas[i].getGravidade(),
					planetas[i].getDensidadeAtmosfera());
		}
		System.out.print("Digite o número do planeta: ");
		int escolha = sc.nextInt();
		Planeta planetaEscolhido = planetas[escolha];
		
		// criar objeto
		
		System.out.print("Digite o nome do objeto: ");
		sc.nextLine(); // consumir quebra de linha
		String nomeObjeto = sc.nextLine();
		
		System.out.print("Digite a massa do objeto (kg): ");
		double massa = sc.nextDouble();
		
		System.out.print("Digite a área de contato (transversal em m²): ");
		double area = sc.nextDouble();
		
		System.out.print("Digite o coeficiente de arraste do objeto (Ex: esfera = 0.47): ");
		double coefArrasto = sc.nextDouble();
		System.out.print("Digite a altura inicial (m) :");
		double alturaInicial = sc.nextDouble();
		System.out.print("Considerar a resistência do ar? (true/false)");
		boolean resistencia = sc.nextBoolean();
		
		Objeto objeto = new Objeto(nomeObjeto, massa, area, coefArrasto);
		Simulacao sim = new Simulacao(objeto, planetaEscolhido, resistencia);
		
		// parametros da simulação
		double deltaT = 0.01;
		objeto.setAltura(alturaInicial);
		
		System.out.println("\n--- Iniciando simulação ---");
		
	
		
		
		// loop simulação
		
		while (objeto.getAltura() > 0 ) {
			sim.atualizar(deltaT);
			System.out.printf("t = %2f s | pos = %2f m | vel = %2f m/s %n",
					sim.getTempo(),
					objeto.getAltura(),
					objeto.getVelocidade());
		}
		System.out.println("Objeto tocou o solo!");
		
		sc.close();
	}

}
