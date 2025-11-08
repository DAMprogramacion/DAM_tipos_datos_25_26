/*
 * Ejercicio1_2.java
 */


public class Ejercicio1_2 {
	
	public static void main (String[] args) {
		//Declara una variable de tipo double denominada millasRecorridadas
		// e inicialı́zala a un valor de 100
		double millasRecorridas = 100;
		//Declara una constante de tipo double denominada MILLAS POR KILOMETRO con el valor 1.609
		final double MILLAS_POR_KILOMETRO = 1.609;
		//Declara una variable de tipo float denominada kilometrosRealizados
		float kilometrosRealizados = (float) ( millasRecorridas * MILLAS_POR_KILOMETRO );
		//mostramos los datos
		System.out.println(millasRecorridas +  " millas son " + kilometrosRealizados + " km");
	}
}

