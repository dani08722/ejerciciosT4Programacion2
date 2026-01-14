package ejercicio05;

public class Vendedor extends Empleado{

	private int cantidadVentas;
	private double dineroPorVenta;//(incentivo)
	
	public Vendedor() {
		super();
	}

	public Vendedor(String nombre, String apellidos, double sueldoBase, int numEmpleado, int cantidadVentas,
			double incentivo) {
		super(nombre, apellidos, sueldoBase, numEmpleado);
		this.cantidadVentas = cantidadVentas;
		this.incentivo = incentivo;
	}

	public int getCantidadVentas() {
		return cantidadVentas;
	}

	public void setCantidadVentas(int cantidadVentas) {
		this.cantidadVentas = cantidadVentas;
	}

	public double getIncentivo() {
		return dineroPorVenta;
	}

	public void setIncentivo(double incentivo) {
		this.dineroPorVenta = incentivo;
	}

	@Override
	public String toString() {
		return super.toString()+"Vendedor [cantidadVentas=" + cantidadVentas + ", dineroPorVenta=" + dineroPorVenta + "]";
	}
	
	public double calcularSueldo(){
		return getSueldoBase()+cantidadVentas*dineroPorVenta;
	}
	
	
	
}
