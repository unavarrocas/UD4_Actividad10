package herencia;

import java.util.ArrayList;

public class GestionEmpleados {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Asalariado> listaAsalariados = new ArrayList<Asalariado>();
		ArrayList<ConsultorExterno> listaExternos = new ArrayList<ConsultorExterno>();
		
		// Añadir valores a listaAsalariados
		
		Asalariado asa1 = new Asalariado(1,"Paco","18/1/1996",1290);
		Asalariado asa2 = new Asalariado(2,"Jose","8/10/1991",1570);
		Asalariado asa3 = new Asalariado(3,"Mikel","12/5/1994",2100);
		
		listaAsalariados.add(asa1);
		listaAsalariados.add(asa2);
		listaAsalariados.add(asa3);
		
		// Añadir valores a listaExternos
		
		ConsultorExterno ext1 = new ConsultorExterno(1,"Miguel","1/7/2000");
		ConsultorExterno ext2 = new ConsultorExterno(2,"Eustaquio","19/8/1980");
		ConsultorExterno ext3 = new ConsultorExterno(3,"Jonny","26/2/1999");
		
		listaExternos.add(ext1);
		listaExternos.add(ext2);
		listaExternos.add(ext3);
		
		// Añadir horas extra
		
		listaAsalariados.get(0).setHorasExtra(2); // asa1
		listaAsalariados.get(1).setHorasExtra(3); // asa2
		listaAsalariados.get(2).setHorasExtra(1); // asa3
		
		listaExternos.get(0).setHorasTrabajadas(8); // ext1
		listaExternos.get(1).setHorasTrabajadas(4); // ext2
		listaExternos.get(2).setHorasTrabajadas(7); // ext3
		
		// Añadir valor al precio del trabajo/hora
		
		for (int i = 0;i < listaAsalariados.size();i++) {
			
			listaAsalariados.get(i).calcularSueldoFinal(40);
			
		}
		
		for (int i = 0;i < listaAsalariados.size();i++) {
			
			listaExternos.get(i).calcularSueldoFinal(40);
			
		}
		
//		for (valor : arrayDeValor)
		
		double gastoTotal = 0;
		
		System.out.println("Empleados asalariados:\n");
		
		for (Asalariado asalariado : listaAsalariados) {
			
			System.out.println("Sueldo final [" + asalariado.getNombre() + "]: " + asalariado.getSueldoFinal());
			
			gastoTotal += asalariado.getSueldoFinal();
			
		}

		System.out.println("\nEmpleados externos:\n");
		
		for (ConsultorExterno externo: listaExternos) {
			
			System.out.println("Sueldo final [" + externo.getNombre() + "]: " + externo.getSueldoFinal());
			
			gastoTotal += externo.getSueldoFinal();
			
		}
		
		System.out.println("");
		
		System.out.println("Gasto total de la empresa: " + gastoTotal);
		

	}

}
