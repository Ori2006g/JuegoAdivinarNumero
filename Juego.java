package modelo;

import java.util.Random;
import java.util.Scanner;

import servicio.Validador;

public class Juego {
	
	private int numeroSecreto;
	private int intentosMaximos;
	private int rangoMinimo;
	private int rangoMaximo;
	
	public Juego() {
		this.rangoMinimo = 1;
		this.rangoMaximo = 100;
		this.intentosMaximos = 7;
	}
	
	public void iniciarJuego(Scanner scanner) {
		
		Random random = new Random();
		Validador validador = new Validador(scanner);
		
		numeroSecreto = random.nextInt(rangoMaximo - rangoMinimo + 1) + rangoMinimo;
		boolean gano = false;
		
		System.out.println("\n===== JUEGO DE ADIVINAR EL NUMERO =====");
		System.out.println("Estoy pensando un número entre " + rangoMinimo + " y " + rangoMaximo + ".");
		System.out.println("Tenés " + intentosMaximos + " intentos para adivinarlo.");
		
		for (int intento = 1; intento <= intentosMaximos; intento++) {
			
			System.out.print("\nIntento " + intento + " de " + intentosMaximos + ". Ingrese un número: ");
			int numeroUsuario = validador.pedirEntero();
			
			if (numeroUsuario == numeroSecreto) {
				System.out.println("¡Felicitaciones! Adivinaste el número correcto.");
				gano = true;
				break;
			} else if (numeroUsuario > numeroSecreto) {
				System.out.println("El número ingresado es demasiado alto.");
			} else {
				System.out.println("El número ingresado es demasiado bajo.");
			}
		}
		
		if (!gano) {
			System.out.println("\nPerdiste. Se terminaron los intentos.");
			System.out.println("El número correcto era: " + numeroSecreto);
		}
	}
	
	public void mostrarInstrucciones() {
		System.out.println("\n===== INSTRUCCIONES =====");
		System.out.println("El programa genera un número aleatorio entre 1 y 100.");
		System.out.println("El usuario debe intentar adivinarlo.");
		System.out.println("Después de cada intento, el programa indica si el número ingresado es alto o bajo.");
		System.out.println("Si el usuario adivina el número, gana.");
		System.out.println("Si se terminan los intentos, pierde.");
	}
}
