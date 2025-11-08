/*
 * ConvertirCelsiusFarenheit.java
 * Programa que convierte la temperatura en grados centígrados
 * a grados farenheit y muestra los datos en consola
 */


public class ConvertirCelsiusFarenheit {
	
	public static void main (String[] args) {
		int centigrados = 35;
		int farenheit   = (centigrados * 9 / 5) + 32 ;
		System.out.println(centigrados + "\u00b0C son " + farenheit + "\u00b0F");
	 
	}
}

