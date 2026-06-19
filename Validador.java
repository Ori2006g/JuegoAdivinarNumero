package servicio;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Validador {
	
	private Scanner scanner;
	
	public Validador(Scanner scanner) {
		this.scanner = scanner;
	}
	
	public int pedirEntero() {
		int numero = 0;
		boolean valido = false;
		
		while (!valido) {
			try {
				numero = scanner.nextInt();
				valido = true;
			} catch (InputMismatchException e) {
				System.out.println("Error: debe ingresar un número entero.");
				scanner.next();
				System.out.print("Ingrese nuevamente: ");
			}
		}
		
		return numero;
	}
}