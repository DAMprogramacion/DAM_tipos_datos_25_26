/**
 * CalculoAreaCirculo1.java
 * Programa que calcula el área de varios círculos
 * @author Manuel Molino
 * @version 1.0
 */


public class CalculoAreaCirculo1 {
	
	public static void main (String[] args) {
		
		double radio = 1.2;
		double area  = Math.PI * Math.pow(radio, 2);
		System.out.println("Un círculo de radio " + radio + " tiene un área de " + area);
		
		radio = 7.8;
		area  = Math.PI * Math.pow(radio, 2);
		System.out.println("Un círculo de radio " + radio + " tiene un área de " + area);
		
		radio = 78;
		area  = Math.PI * Math.pow(radio, 2);
		System.out.println("Un círculo de radio " + radio + " tiene un área de " + area);
	}
}

