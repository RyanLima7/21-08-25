package aula_21_08;

public class Bicicleta extends VelocidadeMedia{

	private static final double VELOCIDADE = 20.0;

	public Bicicleta(String modelo) {
		super(modelo);
	}

	public double calcularTempo(double distancia) {
		return distancia / VELOCIDADE;
	}

}
