package aula_21_08;

public class Onibus extends VelocidadeMedia {

	private static final double VELOCIDADE = 60.0;
	private final int numeroParadas;

	public Onibus(String modelo, int numeroParadas) {
		super(modelo);
		this.numeroParadas = Math.max(0, numeroParadas);
	}

	public double calcularTempo(double distancia) {
		return (distancia / VELOCIDADE) + (numeroParadas * 0.25 );
	}

}
