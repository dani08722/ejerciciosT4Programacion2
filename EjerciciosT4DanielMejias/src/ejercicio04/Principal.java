package ejercicio04;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Producto p1=new Electronica(1, "Portatil", 800.0, 15.0);
		Producto p2=new Alimentacion(2, "Patatas", 2.0, 1);
		Producto p3=new Alimentacion(3, "Chocos", 30.0, 4);
		Producto p4=new Electronica(4, "iPad", 500.0, 15.0);
		
		LineaDeVenta lv1=new LineaDeVenta(p1, 1);
		LineaDeVenta lv2=new LineaDeVenta(p2, 4);
		LineaDeVenta lv3=new LineaDeVenta(p3, 1);
		LineaDeVenta lv4=new LineaDeVenta(p4, 6);
		
		LineaDeVenta lista[]= {lv1,lv2,lv3,lv4};
		
		Venta v=new Venta(lista);
		
		System.out.println(v);
		
		
		System.out.println("La cantidad más grande a sido de: "+v.buscarPorCantidadDesc());
		
		System.out.println("La cantidad más pequeña a sido de: "+v.buscarPorCantidadAsc());
		
		System.out.println("El total es: "+v.calcularTotal(20, 0));
		System.out.println("Pero por la compra de tantos productos le vamos a hacer un descuento, el total es: "+v.aplicarDescuento(50, 0));
		System.out.println("Pero por su mala actitud le vamos a añadir un extra, el total es: "+v.aplicarExtra(20, 0));
	}

}
