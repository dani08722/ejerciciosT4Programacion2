package ejercicio02v2;

public class Documento {

	public Documento() {
		super();
	}

	public void imprimirEncabezado(Empresa e, String direccion) {
		System.out.println("Nombre de la empresa: "+e.getNombreEmpresa());
		System.out.println("CIF: "+e.getCIF());
	}
	
}
