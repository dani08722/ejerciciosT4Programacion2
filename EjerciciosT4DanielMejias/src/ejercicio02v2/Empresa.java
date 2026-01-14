package ejercicio02v2;

public class Empresa {

	private String nombreEmpresa;
	private String CIF;
	
	public Empresa(String nombreEmpresa, String cIF) {
		super();
		this.nombreEmpresa = nombreEmpresa;
		CIF = cIF;
	}

	public String getNombreEmpresa() {
		return nombreEmpresa;
	}

	public void setNombreEmpresa(String nombreEmpresa) {
		this.nombreEmpresa = nombreEmpresa;
	}

	public String getCIF() {
		return CIF;
	}

	public void setCIF(String cIF) {
		CIF = cIF;
	}

	@Override
	public String toString() {
		return "Empresa [nombreEmpresa=" + nombreEmpresa + ", CIF=" + CIF + "]";
	}
	
	
	
}
