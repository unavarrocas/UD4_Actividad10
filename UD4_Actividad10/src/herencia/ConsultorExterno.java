package herencia;

public class ConsultorExterno extends Empleado {
	
	private double horasTrabajadas;
	private double sueldoFinal;
	
	// CONSTRUCTOR
	
	public ConsultorExterno(int id, String nombre, String fechaNacimiento) {
		
		super(id, nombre, fechaNacimiento,0); /*Ultimo 0 para definir a 0 el sueldo base*/
		this.horasTrabajadas = 0;
		this.sueldoFinal = 0;
		
	}
	
	// GETTERS Y SETTERS

	public double getHorasTrabajadas() {
		return horasTrabajadas;
	}

	public void setHorasTrabajadas(double horasTrabajadas) {
		this.horasTrabajadas = horasTrabajadas;
	}

	public double getSueldoFinal() {
		return sueldoFinal;
	}
	
	// METODOS
	
	public double calcularSueldoFinal (double pagoPorHora) {
		
		sueldoFinal += horasTrabajadas * pagoPorHora;
		
		return sueldoFinal;
		
	}
	
	


}
