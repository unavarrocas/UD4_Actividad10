package herencia;

public class Empleado {
	
	private int id;
	private String nombre;
	private String fechaNacimiento;
	private double sueldoBase;
	
	// CONSTRUCTOR
	
	public Empleado(int id, String nombre, String fechaNacimiento, double sueldoBase) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.fechaNacimiento = fechaNacimiento;
		this.sueldoBase = sueldoBase;
	}
	
	// GETTERS Y SETTERS

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(String fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public double getSueldoBase() {
		return sueldoBase;
	}

	public void setSueldoBase(double sueldoBase) {
		this.sueldoBase = sueldoBase;
	}
	
	// toString

	@Override
	public String toString() {
		return "Empleado [id=" + id + ", nombre=" + nombre + ", fechaNacimiento=" + fechaNacimiento + ", sueldoBase="
				+ sueldoBase + "]";
	}
	
	
	
	

}
