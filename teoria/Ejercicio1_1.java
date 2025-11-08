/*
 * Ejercicio1_1.java
 */


public class Ejercicio1_1 {
	
	public static void main (String[] args) {
		//Declara una variable de tipo float denominada millasRecorridadas
		// e inicialı́zala a un valor de 100
		float millasRecorridas = 100;
		//Declara una constante de tipo float denominada MILLAS POR KILOMETRO con el valor 1.609
		final float MILLAS_POR_KILOMETRO = 1.609f;
		//Declara una variable de tipo double denominada kilometrosRealizados
		double kilometrosRealizados = millasRecorridas * MILLAS_POR_KILOMETRO;
		//mostramos los datos
		System.out.println(millasRecorridas +  " millas son " + kilometrosRealizados + " km");
	}
}

