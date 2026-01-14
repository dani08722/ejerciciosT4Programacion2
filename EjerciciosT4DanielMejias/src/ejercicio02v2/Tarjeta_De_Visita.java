package ejercicio02v2;

public class Tarjeta_De_Visita extends Documento{

	private String nombreTrabajador;
	private String numeroTelefono;
	
	public Tarjeta_De_Visita(String nombreTrabajador, String numeroTelefono) {
		super();
		this.nombreTrabajador = nombreTrabajador;
		this.numeroTelefono = numeroTelefono;
	}
	
	public void imprimirEncabezado(Empresa e, String direccion) {
		super.imprimirEncabezado(e,direccion);
		System.out.println("Direccion: "+direccion);
		System.out.println("Nombre trabajador: "+nombreTrabajador);
		System.out.println("Número teléfono: "+numeroTelefono);
	}
	
	
}
