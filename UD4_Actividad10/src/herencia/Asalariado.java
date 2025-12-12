package herencia;

public class Asalariado extends Empleado {
	
	private double sueldoFinal;
	private double horasExtra;
	
	// CONSTRUCTOR
	
	public Asalariado(int id, String nombre, String fechaNacimiento, double sueldoBase) {
		
		super(id, nombre, fechaNacimiento, sueldoBase);
		this.sueldoFinal = sueldoBase;
		this.horasExtra = 0;
		
	}
	
	// GETTERS Y SETTERS

	public double getHorasExtra() {
		return horasExtra;
	}

	public void setHorasExtra(double horasExtra) {
		this.horasExtra = horasExtra;
	}
	
	public double getSueldoFinal() {
		return sueldoFinal;
	}
	
	// METODOS

	public double calcularSueldoFinal (double pagoPorHora) {
		
		sueldoFinal += pagoPorHora * this.horasExtra;
		
		return sueldoFinal;
		
	}

}
