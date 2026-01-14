package ejercicio02v2;

public class Carta extends Documento{
	
	private String fecha;

	public Carta(String fecha) {
		super();
		this.fecha = fecha;
	}
	
	public void imprimirEncabezado(String nombreEmpresa) {
		super.imprimirEncabezado(nombreEmpresa);
		System.out.println("Fecha: "+fecha);
	}

}
