package principal;

import java.util.Scanner;

import modelo.Juego;
import servicio.Validador;

public class Main {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		Validador validador = new Validador(scanner);
		Juego juego = new Juego();
		
		int opcion;
		
		do {
			System.out.println("\n===== MENU PRINCIPAL =====");
			System.out.println("1. Jugar");
			System.out.println("2. Ver instrucciones");
			System.out.println("3. Salir");
			System.out.print("Ingrese una opción: ");
			
			opcion = validador.pedirEntero();
			
			switch (opcion) {
			
			case 1:
				juego.iniciarJuego(scanner);
				break;
				
			case 2:
				juego.mostrarInstrucciones();
				break;
				
			case 3:
				System.out.println("Saliendo del programa...");
				break;
				
			default:
				System.out.println("Opción no válida. Intente nuevamente.");
				break;
			}
			
		} while (opcion != 3);
		
		scanner.close();
	}
}