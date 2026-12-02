package ejercicio_1;

import java.util.Scanner;

	public class ejercicio1 {
	    public static void main(String[] args) {
	        Scanner teclado = new Scanner(System.in);

	        double[] numeros = new double[10];

	        for (int i = 0; i < 10; i++) {
	            System.out.println("Introduce un número real:");
	            numeros[i] = teclado.nextDouble();
	        }

	        for (int i = 0; i < 10; i++) {
	            System.out.println(numeros[i]);
	        }

	    
	    }
	}