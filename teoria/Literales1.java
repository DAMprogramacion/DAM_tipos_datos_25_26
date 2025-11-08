/*
 * Literales1.java
 * 
 *Programa para trabajar con literales de números
 * y tipos correspondientes, para representación 
 * entera y decima
 */


public class Literales1 {
	
	public static void main (String[] args) {
		//números enteros
		byte nByte = 12;
		System.out.println("Nº byte: " + nByte);
		short nShort = -12;
		System.out.println("Nº short: " + nShort);
		int nInt = 12_000;
		System.out.println("Nº int: " + nInt);
		long nLong = 12_000L;  //literal long
		System.out.println("Nº long: " + nLong);
		
		//números decimales
		float nFloat = 2; //literal int coge en el float
		nFloat = 2.2F;
		System.out.println("Nº float: " + nFloat);
		double nDouble = 23.23;
		nDouble = 12e21; //notación científica
		System.out.println("Nº double: " + nDouble);

		//números en binario, octal y hexadecimal
		int nBinario = 0b111;
		System.out.println("Nº binario 111: " + nBinario);
		int nOctal = 017;
		System.out.println("Nº octal 17: " + nOctal);
		int nHexadecimal = 0x2a;
		System.out.println("Nº hexadecimal 111: " + nHexadecimal);

		
		
		
		
	}
}

