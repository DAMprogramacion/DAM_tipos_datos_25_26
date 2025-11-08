/**
 * ComputarAreaCirculo.java
 * Programa que calcula el área de un círculo
 * dado el radio, el resultado lo mostramos
 * en consola.
 * En esta versión se declara y se inicializa a la vez
 * @author Manuel Molino
 * @version 1.1
 */


public class ComputarAreaCirculo_1 {
	
	public static void main (String[] args) {
		
		
		//declaramos e inicializamos las variables
		double radio = 22.6;
		double area  = 3.14 * radio * radio;
		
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

