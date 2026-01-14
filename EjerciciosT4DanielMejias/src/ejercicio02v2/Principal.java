package ejercicio02v2;

import utilidades.Leer;

public class Principal {

	public static void main(String[] args) {
		
		Empresa e=new Empresa("Salesianos", "1a");
		
		Tarjeta_De_Visita t1=new Tarjeta_De_Visita("Ángel", "1");
		t1.imprimirEncabezado(e,"Don Bosco");
		
		
		
		
		
		/*
		String nombreEmpresa;
		
		Tarjeta_De_Visita t1=new Tarjeta_De_Visita("Dani", "644 44 44 44");
		System.out.println("Diga el nombre empresa:");
		nombreEmpresa=Leer.dato();
		t1.imprimirEncabezado(nombreEmpresa);
	*/
		
		
		
	}	
		
}
