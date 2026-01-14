package ejercicio02;

import utilidades.Leer;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String nombreEmpresa;
		
		System.out.println("Nombre empresa:");
		nombreEmpresa=Leer.dato();
		
		Tarjeta_De_Visita t1=new Tarjeta_De_Visita("Salesianos", "Triana", "1", "a@a.com", "Condes de Bustillo 17");
		t1.imprimirEncabezado();
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		
		Carta c1=new Carta("Salesianos", "Triana", "12/12/25", "Ángel", "Ángel Naranjo");
		c1.imprimirEncabezado();
		
		
		
		
		/*
		
		String nombreEmpresa, letraRepresentativa, numeroTelefono, correo, direccion, fecha, personaEscribe, personaDestinataria;
		
		
		//Case 1
		System.out.println("Nombre de la empresa:");
		nombreEmpresa=Leer.dato();
		System.out.println("Letra representativa:");
		letraRepresentativa=Leer.dato();
		
		Documento d1=new Documento(nombreEmpresa, letraRepresentativa);
		
		d1.imprimirEncabezado(nombreEmpresa, letraRepresentativa);
		
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
				
		
		
		
		
		
		
		
		
		
		
		//Case 2
		System.out.println("Nombre de la empresa:");
		nombreEmpresa=Leer.dato();
		System.out.println("Letra representativa:");
		letraRepresentativa=Leer.dato();
		System.out.println("Numero de telefono:");
		numeroTelefono=Leer.dato();
		System.out.println("Correo");
		correo=Leer.dato();
		System.out.println("Dirección");
		direccion=Leer.dato();
		
		Tarjeta_De_Visita tv1=new Tarjeta_De_Visita(nombreEmpresa, letraRepresentativa, numeroTelefono, correo, direccion);
		
		tv1.imprimirEncabezado(nombreEmpresa, letraRepresentativa, numeroTelefono, correo, direccion);
		
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		
		
		
		
		
		
		
		
		
		
		
		
		//Case 3
		System.out.println("Nombre de la empresa:");
		nombreEmpresa=Leer.dato();
		System.out.println("Letra representativa:");
		letraRepresentativa=Leer.dato();
		System.out.println("Fecha:");
		fecha=Leer.dato();
		System.out.println("Escrito por:");
		personaEscribe=Leer.dato();
		System.out.println("Para:");
		personaDestinataria=Leer.dato();
		
		
		Carta c1=new Carta(nombreEmpresa, letraRepresentativa, fecha, personaEscribe, personaDestinataria);
		
		c1.imprimirEncabezado(nombreEmpresa, letraRepresentativa, fecha, personaEscribe, personaDestinataria);
		*/
	}

}
