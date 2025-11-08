/*
 * Ambito.java
 * Ejemplo de variables y ámbitos
 */


public class Ambito {
	
	static int variableClase = 10;
	
	public static void main (String[] args) {
		System.out.println("========AMBITO MAIN============");
		variableClase++;
		System.out.println("Variable de clase, valor: " + variableClase);
		int variableLocal = 100;
		System.out.println("Variable local, valor: " + variableLocal--);
		
		{
			System.out.println("========AMBITO INTERNO===========");
			//int variableLocal = 100;
			int variableAmbito = 1_000;
			System.out.println("Variable de clase, valor: " + --variableClase);
			System.out.println("Variable local, valor: " + ++variableLocal);
			System.out.println("Variable ambito, valor: " + variableAmbito++);
		}
		
		System.out.println("========AMBITO MAIN============");
		System.out.println("Variable de clase, valor: " + --variableClase);
		System.out.println("Variable local, valor: " + ++variableLocal);
		//System.out.println("Variable ambito, valor: " + variableAmbito++);
		
		jugarConVariablesYAmbito();

	}

	public static void jugarConVariablesYAmbito() {
		System.out.println("========AMBITO NUEVO MÉTODO=========");

		variableClase++;
		//variableLocal++;
		int variableLocal = 100;
		{
			int variableAmbito1 = 25;
			variableClase--;
			variableLocal++;
			System.out.println("========AMBITO 1 EN NUEVO MÉTODO=========");
			System.out.println("Variable de clase, valor: " + --variableClase);
			System.out.println("Variable local, valor: " + ++variableLocal);
			System.out.println("Variable ambito1, valor: " + ++variableAmbito1);
			{
				int variableAmbito2 = 101;
				variableAmbito1 *= 25;
				variableClase--;
				variableLocal++;
				System.out.println("========AMBITO 2 EN NUEVO MÉTODO=========");
				System.out.println("Variable de clase, valor: " + --variableClase);
				System.out.println("Variable local, valor: " + ++variableLocal);
				System.out.println("Variable ambito1, valor: " + ++variableAmbito1);
				System.out.println("Variable ambito2, valor: " + ++variableAmbito2);
			}
			
			System.out.println("========AMBITO 1 EN NUEVO MÉTODO=========");
			System.out.println("Variable de clase, valor: " + --variableClase);
			System.out.println("Variable local, valor: " + ++variableLocal);
			System.out.println("Variable ambito1, valor: " + ++variableAmbito1);
			//System.out.println("Variable ambito2, valor: " + ++variableAmbito2);
		}
		System.out.println("========AMBITO NUEVO MÉTODO=========");
		System.out.println("Variable de clase, valor: " + --variableClase);
		System.out.println("Variable local, valor: " + ++variableLocal);
		//System.out.println("Variable ambito1, valor: " + ++variableAmbito1);
		//System.out.println("Variable ambito2, valor: " + ++variableAmbito2);
	}
}

