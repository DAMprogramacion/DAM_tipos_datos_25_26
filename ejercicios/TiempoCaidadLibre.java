/*
 * TiempoCaidadLibre.java
 * Programa que calcula el tiempo
 * de caída libre
 */


public class TiempoCaidadLibre {
	
	public static void main (String[] args) {
		
		final float ACELERACION_GRAVEDAD = 9.8f;
		float altura = 1;
		float tiempoCaida = (float) Math.sqrt(2 * altura / ACELERACION_GRAVEDAD);
		System.out.println("Un cuerpo que cae de la altura " + altura + "m tarda " + tiempoCaida + 's'); 
		
		altura = 2.5F  ;
		tiempoCaida = (float) Math.sqrt(2 * altura / ACELERACION_GRAVEDAD);
		System.out.println("Un cuerpo que cae de la altura " + altura + "m tarda " + tiempoCaida + 's'); 
		
	}
}

