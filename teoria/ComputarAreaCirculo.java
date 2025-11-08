/**
 * ComputarAreaCirculo.java
 * Programa que calcula el área de un círculo
 * dado el radio, el resultado lo mostramos
 * en consola
 * @author Manuel Molino
 * @version 1.0
 */


public class ComputarAreaCirculo {
	
	public static void main (String[] args) {
		
		double radio; //declaro una variable para almacenar el radio, valor que puede tener cifras decimales
		double area;  //declaro una varialbe para almacenar el resultado de la operación, posibles decimales
		
		//inicializar las variables
		radio = 22.6;
		area  = 3.14 * radio * radio;
		
		//mostramos el resultado en consola
		/*System.out.println("Área del círculo:");
		System.out.println(area);*/
		System.out.println("El área de un círculo de radio: " + radio + " vale: " + area );
		
		System.out.println("=====================================");
		//cambiar el valor del radio a 1, y volver a calcular y mostrar:
		radio = 1;
		area  = 3.14 * radio * radio;
		System.out.println("El área de un círculo de radio: " + radio + " vale: " + area );

		
		
	}
		
		
		
}

