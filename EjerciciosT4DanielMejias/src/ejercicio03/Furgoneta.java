package ejercicio03;

public class Furgoneta extends Vehiculo{
	
	private double cantidadF;

	public Furgoneta(int tipoEmisiones, double cantidadF) {
		super(tipoEmisiones);
		this.cantidadF = cantidadF;
	}

	@Override
	public String toString() {
		return super.toString()+"Furgoneta [cantidadF=" + cantidadF + "]";
	}

	public double calcularImpuesto(double porc) {
		return super.calcularImpuesto((porc)+cantidadF);
	}
	
}
