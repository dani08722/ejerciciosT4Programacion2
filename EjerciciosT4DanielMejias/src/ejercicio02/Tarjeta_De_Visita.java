package ejercicio02;

public class Tarjeta_De_Visita extends Documento{

	private String numeroTelefono;
	private String correo;
	private String direccion;

	public Tarjeta_De_Visita(String nombreEmpresa, String letraRepresentativa, String numeroTelefono, String correo, String direccion) {
		super(nombreEmpresa, letraRepresentativa);
		this.numeroTelefono = numeroTelefono;
		this.correo = correo;
		this.direccion = direccion;
	}

	public String getNumeroTelefono() {
		return numeroTelefono;
	}

	public void setNumeroTelefono(String numeroTelefono) {
		this.numeroTelefono = numeroTelefono;
	}

	@Override
	public String toString() {
		return super.toString()+"Tarjeta_De_Visita [numeroTelefono=" + numeroTelefono + "]";
	}
	
	public void imprimirEncabezado() {
		super.imprimirEncabezado();
		System.out.println("Dirección: "+direccion+"\t\t\t\t\tNúmero de teléfono: "+numeroTelefono);
		System.out.println("Correo venta al publico: "+correo);
	}
	
	
	
	
}
