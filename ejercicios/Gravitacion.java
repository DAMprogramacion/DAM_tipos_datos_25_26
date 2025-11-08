/*
 * Gravitacion.java
 * Programa que realiza cálculos
 * gravitarios de atracción entre
 * cuerpos celestes
 */


public class Gravitacion {
	
	public static void main (String[] args) {
		
		final double GRAVITACION_UNIVERSAL = 6.67e-11;
		final double MASA_TIERRA           = 5.97e24;
		final double MASA_LUNA             = 7.35e22;
		final long DISTANCIA_TIERRA_LUNA    = 384_000_000;
		
		double fuerzaAtraccionTierraLuna = 
			GRAVITACION_UNIVERSAL * MASA_TIERRA * MASA_LUNA / (DISTANCIA_TIERRA_LUNA * DISTANCIA_TIERRA_LUNA); 
	
		System.out.println("La fuerza de atracción entre Tierra y Luna es " + fuerzaAtraccionTierraLuna + 'N');
	
		final double MASA_SOL           = 1.99e30;
		final double DISTANCIA_TIERRA_SOL = 150_000_000_000L; 
		double fuerzaAtraccionTierraSol = 
			GRAVITACION_UNIVERSAL * MASA_TIERRA * MASA_SOL / (DISTANCIA_TIERRA_SOL * DISTANCIA_TIERRA_SOL);
			
		System.out.println("La fuerza de atracción entre Tierra y Sol es " + fuerzaAtraccionTierraSol + 'N');
	
			
			
	
	
	}
}

