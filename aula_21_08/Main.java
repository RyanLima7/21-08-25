package aula_21_08;

import java.util.Scanner;

public class Main {

	public static void calcularTempo100km(VelocidadeMedia[] velocidadeMedia) {
		Scanner scanner = new Scanner(System.in);
		for (VelocidadeMedia v : velocidadeMedia) {

			double tempo = v.calcularTempo(100);
			System.out.println("Digite quantas vezes você vai parar ");
			int numParada = scanner.nextInt();
			System.out.printf("%s.%.2f horas\n" + v.getModelo() + " " + tempo);
		}
	}

	public static void main(String[] args) {
		VelocidadeMedia b = new Bicicleta("Bicicleta");
		VelocidadeMedia c = new Carro("Carro");
		VelocidadeMedia o = new Onibus("Onibus", 0);
		VelocidadeMedia[] vs = { b, c, o };

		calcularTempo100km(vs);
	}
}
