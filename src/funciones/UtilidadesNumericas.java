package funciones;

public interface UtilidadesNumericas {

	/**
	 * Versión sobrecargada de {@link #esPrimo(long)}.
	 * 
	 * @param num el número introducido por el usuario.
	 * @return {@code true} si el número es primo o {@code false} si no lo es.
	 */
	public static boolean esPrimo(int num) {
		return esPrimo((long) num);
	}

	/**
	 * Evalúa si el número pasado por parámetro es primo o no.
	 * 
	 * @param num el número introducido por el usuario.
	 * @return {@code true} si el número es primo o {@code false} si no lo es.
	 */
	public static boolean esPrimo(long num) {
		return contarDivisores(num) == 2;
	}

	/**
	 * Versión sobrecargada de {@link #contarDivisores(long)}.
	 * 
	 * @param num el número introducido por el usuario.
	 * @return el número de divisores de {@code num}.
	 */
	public static int contarDivisores(int num) {
		return contarDivisores((long) num);
	}

	/**
	 * Cuenta el número de divisores del entero pasado por parámetro.
	 * 
	 * @param num el número introducido por el usuario.
	 * @return el número de divisores de {@code num}.
	 */
	public static int contarDivisores(long num) {
		int contador = 0;
		for (int i = 1; i <= num; i++)
			if (num % i == 0)
				contador++;
		return contador;
	}

	/**
	 * Devuelve la suma de los números de 1 hasta num.
	 * 
	 * @param num el número introducido por el usuario.
	 * @return la suma de los números hasta {@code num}.
	 */
	public static int sumarHasta(int num) {
		int suma = 0;
		for (int i = 1; i <= num; i++)
			suma += i;
		return suma;
	}

	/**
	 * Devuelve una cadena con un número repetido de {@code símbolo}
	 * 
	 * @param longitud la longitud de la cadena.
	 * @param simbolo el símbolo a escribir.
	 * @return la cadena resultante.
	 */
	public static String generarBarra(int longitud, char simbolo) {
		String barra = "";
		for (int i = 0; i < longitud; i++)
			barra += simbolo;
		return barra;
	}

	/**
	 * Devuelve una cadena con la categoría del número.
	 * 
	 * @param num el número introducido por el usuario.
	 * @return la categoría de {@code num}.
	 */
	public static String clasificarNumero(int num) {
		String categoria = "";
		if (num <= 50)
			categoria = "Bajo";
		else if (num <=200)
			categoria = "Medio";
		else
			categoria = "Alto";
		return categoria;
	}

	/**
	 * Lee un entero positivo por teclado y repite la solicitud mientras el usuario introduzca
	 * valores negativos
	 * 
	 * @return el número {@code num} introducido por el usuario.
	 */
	public static int leerEnteroPositivo() {
		boolean correcto = false;
		int num = -1;
		do {
			try {
				System.out.print("Introduzca un número positivo: ");
				num = Integer.parseInt(System.console().readLine());
				correcto = num >= 0;
				if (!correcto) System.out.println("El número debe ser mayor o igual a 0.");
			} catch (NumberFormatException e) {
				System.out.println("El número debe ser un entero.");
			} catch (Exception e) {
				System.out.println("Ha ocurrido un error inesperado.");
			}
		} while (!correcto);
		return num;
	}
}