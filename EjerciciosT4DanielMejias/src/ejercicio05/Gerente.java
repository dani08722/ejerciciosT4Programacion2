package ejercicio05;

public class Gerente extends Empleado{

	private double impuesto;
	
	public Gerente() {
		super();
	}
	
	public Gerente(String nombre, String apellidos, double sueldoBase, int numEmpleado, double impuesto) {
		super(nombre, apellidos, sueldoBase, numEmpleado);
		this.impuesto = impuesto;
	}

	@Override
	public String toString() {
		return super.toString()+"Gerente [impuesto=" + impuesto + "]";
	}
	
	public double calcularSueldo(){
		double cien=100.0;
		return getSueldoBase()-getSueldoBase()*impuesto/cien;
	}
	
}
