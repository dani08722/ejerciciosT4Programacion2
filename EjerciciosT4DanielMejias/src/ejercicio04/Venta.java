package ejercicio04;

import java.util.Arrays;

public class Venta {

	private LineaDeVenta lista[];
	
	public Venta() {
		super();
	}

	public Venta(LineaDeVenta[] lista) {
		super();
		this.lista = lista;
	}

	public LineaDeVenta[] getLista() {
		return lista;
	}

	public void setLista(LineaDeVenta[] lista) {
		this.lista = lista;
	}

	@Override
	public String toString() {
		return "Venta [lista=" + Arrays.toString(lista) + "]";
	}
	
	public double calcularTotal(double desc, int tope) {
		double total=0.0;
		for (int i = 0; i < lista.length; i++) {
			total=total+calcularUna(lista[i],desc,tope);
			//total=total+lista[i].calcularSubtotal(desc, tope);
		}
		return total;
	}
	
	public double aplicarDescuento(double descuento, int tope) {
		double cien=100.0;
		return calcularTotal(descuento, tope)-calcularTotal(descuento, tope)*descuento/cien;
	}
	
	public double aplicarExtra(double descuento, int tope) {
		double cien=100.0;
		return calcularTotal(descuento, tope)+calcularTotal(descuento, tope)*descuento/cien;
	}
	
	public int buscarPorCantidadDesc() {
		int mayor=0;
		for (int i = 0; i < lista.length; i++) {
			if(lista[i].getCantidad() > mayor) {
				mayor=lista[i].getCantidad();
			}
		}
		return mayor;
	}
	
	public int buscarPorCantidadAsc() {
		int menor=lista[0].getCantidad();
		for (int i = 0; i < lista.length; i++) {
			if(lista[i].getCantidad() < menor) {
				menor=lista[i].getCantidad();
			}
		}
		return menor;
	}
	
	
	public double calcularUna (LineaDeVenta lv,double desc, int tope) {
		return lv.calcularSubtotal(desc, tope);
	}
	
}
