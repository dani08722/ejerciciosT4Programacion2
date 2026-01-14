package ejercicio03;

public class Coche extends Vehiculo{

	private double potencia;

	public Coche(int tipoEmisiones, double potencia) {
		super(tipoEmisiones);
		this.potencia = potencia;
	}

	@Override
	public String toString() {
		return super.toString()+"Coche [potencia=" + potencia + "]";
	}
	
	public double calcularImpuesto(double porc) {
		double den=100.0;
		return super.calcularImpuesto(porc)+(potencia*(porc/den));
	}
	
	
}
