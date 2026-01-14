package ejercicio04;

public class Alimentacion extends Producto{

	private int diasCaducidad;
	
	public Alimentacion() {
		super();
	}

	public Alimentacion(int id, String nombre, double precioU, int diasCaducidad) {
		super(id, nombre, precioU);
		this.diasCaducidad = diasCaducidad;
	}
	
	public int getDiasCaducidad() {
		return diasCaducidad;
	}

	public void setDiasCaducidad(int diasCaducidad) {
		this.diasCaducidad = diasCaducidad;
	}

	@Override
	public String toString() {
		return super.toString()+"Alimentacion [diasCaducidad=" + diasCaducidad + "]";
	}

	@Override
	public double calcularPVP(double desc, int tope) {
		double cien=100.0;
		if (diasCaducidad<=tope) {
			return getPrecioU()-getPrecioU()*desc/cien;
		}else {
			return getPrecioU();
		}
		
	}
	
	public void avisar (int tope) {
		if(diasCaducidad<=tope) {
			System.out.println("Queda poco para caducar");
		}
	}

	
	
}
