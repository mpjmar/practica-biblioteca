import funciones.UtilidadesNumericas;

public class App {

	public static final String RESET = "\u001B[0m";
	public static final String ROJO = "\u001B[31m";
	public static final String VERDE = "\u001B[32m";
	public static final String AMARILLO = "\u001B[33m";
	public static final String AZUL = "\u001B[34m";
	public static final String MAGENTA = "\u001B[35m";
	public static final String CIAN = "\u001B[36m";
	public static final String BLANCO = "\u001B[37m";

    public static void main(String[] args) throws Exception {

		System.out.print("¿Cuantos números quiere introducir?: ");
		int cantidad = Integer.parseInt(System.console().readLine());
		
		for (int i = 0; i < cantidad; i++) {
			int num = UtilidadesNumericas.leerEnteroPositivo();
			System.out.println(VERDE + "Número: " + MAGENTA + num);
			System.out.println("Primo: " + AZUL + 
								UtilidadesNumericas.esPrimo(num) + RESET);
			System.out.println(MAGENTA + "Divisores: " + 
								UtilidadesNumericas.contarDivisores(num));
			System.out.println("Suma hasta num: " + 
								UtilidadesNumericas.sumarHasta(num) + RESET);
			System.out.println(VERDE + "Clasificación: " + 
								UtilidadesNumericas.clasificarNumero(num));
			System.out.println("Representación " + MAGENTA + "en barra: " + VERDE + 
								UtilidadesNumericas.generarBarra(num / 10, '#')
								+ " (longitud = n / 10)");
			System.out.println("----------------------------------------------\n" + RESET);
		}
	}
}
