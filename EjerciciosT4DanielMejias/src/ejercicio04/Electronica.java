package ejercicio04;

public class Electronica extends Producto{

	private double impuesto;
	
	public Electronica() {
		super();
	}

	public Electronica(int id, String nombre, double precioU, double impuesto) {
		super(id, nombre, precioU);
		this.impuesto = impuesto;
	}
	
	public double getImpuesto() {
		return impuesto;
	}

	public void setImpuesto(double impuesto) {
		this.impuesto = impuesto;
	}
	
	@Override
	public String toString() {
		return super.toString()+"Electronica [impuesto=" + impuesto + "]";
	}

	@Override
	public double calcularPVP(double desc, int tope) {
		double cien=100.0;
		return getPrecioU()+getPrecioU()*impuesto/cien;
		
	}

}
