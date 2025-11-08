/**
 * CalculoAreaCirculo2.java
 * Programa que calcula el área de varios círculos
 * usamos un método para calcular el área
 * y mostrarla por consola
 * @author Manuel Molino
 * @version 2.0
 */


public class CalculoAreaCirculo2 {
	
	public static void main (String[] args) {
		
		double radio = 1.2;
		mostrarAreaCirculo(radio);
		radio = 7.8;
		mostrarAreaCirculo(radio);
		radio = 78;
		mostrarAreaCirculo(radio);
		
	}
	public static void mostrarAreaCirculo(double radio) {
		double area  = Math.PI * Math.pow(radio, 2);
		System.out.println("Un círculo de radio " + radio + " tiene un área de " + area);
	}
}

