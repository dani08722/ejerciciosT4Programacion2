package ejercicio05;

import java.util.Arrays;

public class Oficina {

	private Empleado lista[];

	public Oficina() {
		super();
	}

	public Oficina(Empleado[] lista) {
		super();
		this.lista = lista;
	}

	@Override
	public String toString() {
		return "Oficina [lista=" + Arrays.toString(lista) + "]";
	}
	
	
	public int findByNumEmpleado(int numEmpleadoBuscar) {
		boolean encontrado;
		int i=0;
		do {
			if(lista[i].getNumEmpleado()==numEmpleadoBuscar) {
				encontrado=true;
				return lista[i].getNumEmpleado();
			}else {
				i++;
			}
			return 0;
		}while(encontrado=false && i<lista.length);
		
	}
	
	
	/*método que calcule el sueldo de un empleado pasándole como parámetro un empleado*/
	
	public double calcularSueldoEmpleado(Empleado p) {
		
	}
	
	/*método que calcule lo gastado por la oficina en total por el pago de sueldos a todos los empleados*/
	
}
