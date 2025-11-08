/**
 * CalculoAreaCirculo3.java
 * Clase que contiene un método que calcula
 * el área de un circulo cuadno se le pasa
 * como parámetro el radio del mismo
 * @author Manuel Molino
 * @version 3.0
 */


public class CalculoAreaCirculo3 {
	
	
	public static void mostrarAreaCirculo(double radio) {
		double area  = Math.PI * Math.pow(radio, 2);
		System.out.println("Un círculo de radio " + radio + " tiene un área de " + area);
	}
	public static void mostrarLongitudCirculo(double radio) {
		double longitud  = 2 * Math.PI * radio;
		System.out.println("Un círculo de radio " + radio + " tiene una longitud de " + longitud);
	}
	
}

