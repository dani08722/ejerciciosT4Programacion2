package ejercicio03;

public class Motocicleta extends Vehiculo{

	private double cilindrada;
	
	
	
	public Motocicleta(int tipoEmisiones, double cilindrada) {
		super(tipoEmisiones);
		this.cilindrada = cilindrada;
	}

	@Override
	public String toString() {
		return super.toString()+"Motocicleta [cilindrada=" + cilindrada + "]";
	}

	public double calcularImpuesto(double porc) {
		double den=100.0;
		return super.calcularImpuesto(porc)+(cilindrada*(porc/den));
	}
}
