package ejercicio03;

public class Vehiculo {
	
	private int tipoEmisiones;//1 cero, 2 eco, 3 b, 4 c
	
	
	public Vehiculo(int tipoEmisiones) {
		super();
		this.tipoEmisiones = tipoEmisiones;
	}

	public int getTipoEmisiones() {
		return tipoEmisiones;
	}

	public void setTipoEmisiones(int tipoEmisiones) {
		this.tipoEmisiones = tipoEmisiones;
	}

	@Override
	public String toString() {
		return "Vehiculo [tipoEmisiones=" + tipoEmisiones + "]";
	}
	

	public double calcularImpuesto(double porc) {
		int impuestos=0;
		switch(tipoEmisiones) {
		case 1: 
			//CERO
			impuestos=20;
			break;
			
		case 2:
			//ECO
			impuestos=60;
			break;
			
		case 3:
			//B
			impuestos=100;
			break;
			
		case 4:
			//C
			impuestos=200;
			break;
		}
		return impuestos;
	}
	
	

}
