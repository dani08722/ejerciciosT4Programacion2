package ejercicio02;

public class Carta extends Documento{

	private String fecha;
	private String personaEscribe;
	private String personaDestinataria;

	

	public Carta(String nombreEmpresa, String letraRepresentativa, String fecha, String personaEscribe,
			String personaDestinataria) {
		super(nombreEmpresa, letraRepresentativa);
		this.fecha = fecha;
		this.personaEscribe = personaEscribe;
		this.personaDestinataria = personaDestinataria;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	@Override
	public String toString() {
		return super.toString()+"Carta [fecha=" + fecha + "]";
	}
	
	public void imprimirEncabezado() {
		super.imprimirEncabezado();
		System.out.println("Escrito por: "+personaEscribe+"\t\t\t\t\t\t\tPara: "+personaDestinataria);
		System.out.println("Escrito el día: "+fecha);
		
	}
	
}
