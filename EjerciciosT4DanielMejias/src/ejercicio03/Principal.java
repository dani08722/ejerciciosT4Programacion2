package ejercicio03;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//En el examen hay que declarar los objetos arriba:
		//Coche c1;
		//Motocicleta m1;
		//Furgoneta f1;
		//Vehiculo v1;
		
		
		//Y luego abajo se instancia con:
		//c1=new Coche()
		//m1=new Motocicleta();
		
		
		Coche c1=new Coche (0,30);
		System.out.println(c1);
		
		System.out.println(c1.calcularImpuesto(25));
		
		
		
		Motocicleta m1=new Motocicleta(2, 4);
		System.out.println(m1);
		
		System.out.println(m1.calcularImpuesto(32));
		
		
		
		Furgoneta f1=new Furgoneta(3, 30);
		System.out.println(f1);		
		
		System.out.println(f1.calcularImpuesto(0));
		
		
		
		Vehiculo v1=new Vehiculo(2);
		System.out.println(v1);
		
	}

}
