/*
 * Constantes.java
 * 
 * Programas para comprobar como funcionan
 * las constantes en java
 * 
 */


public class Constantes{
	
	public static void main (String[] args) {
		//variable
		int x = 18;
		x -= 10;
		System.out.println("Incrementando el valor de x: " + x++);
		System.out.println("Valor de x: " + x);
		
		//constantes
		final int Y = 18;
		//Y++;
		final String CADENA = "hola mundo";
		//CADENA = "pepe";
		
		//una variable se puede declarar
		int xx;
		//se puede inicializar
		xx = 12;
		//intento hacer lo mismo en una constante:
		final int YY;
		YY = 11;  //se recomianda no hacerlo
			
		
	}
}

