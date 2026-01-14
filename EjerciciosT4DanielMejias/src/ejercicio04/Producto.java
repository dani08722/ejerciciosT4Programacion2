package ejercicio04;

public abstract class Producto {

	private int id;
	private String nombre;
	private double precioU;
	
	public Producto() {
		super();
	}

	public Producto(int id, String nombre, double precioU) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.precioU = precioU;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public double getPrecioU() {
		return precioU;
	}

	public void setPrecioU(double precioU) {
		this.precioU = precioU;
	}
	
	@Override
	public String toString() {
		return "Producto [id=" + id + ", nombre=" + nombre + ", precioU=" + precioU + "]";
	}

	public abstract double calcularPVP(double desc, int tope);
	
}
