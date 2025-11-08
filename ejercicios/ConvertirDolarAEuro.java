/*
 * ConvertirDolarAEuro.java
 * Programa que convierte los dolares a euros
 */


public class ConvertirDolarAEuro {
	
	public static void main (String[] args) {
		final float DOLARES_A_EUROS = 1.17F;
		float dolares = 26.68F;
		float euros   = dolares * DOLARES_A_EUROS;
		//25.2 € son 26.68 $
		System.out.println(euros + " euros son " + dolares + " dolares "); 
		System.out.println(euros + " € son " + dolares + " $ "); 
		System.out.println(euros + " \u20ac son " + dolares + " \u0024 "); 


	}
}

