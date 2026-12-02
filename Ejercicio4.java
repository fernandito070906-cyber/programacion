package ejercicio_4;

import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        int[] numeros = new int[20];
        int sumaPositivos = 0;
        int sumaNegativos = 0;

        for (int i = 0; i < 20; i++) {
            System.out.println("Introduce un número entero:");
            numeros[i] = teclado.nextInt();
        }

        for (int i = 0; i < 20; i++) {
            if (numeros[i] > 0) {
                sumaPositivos = sumaPositivos + numeros[i];
            }

            if (numeros[i] < 0) {
                sumaNegativos = sumaNegativos + numeros[i];
            }
        }

        System.out.println("La suma de los positivos es: " + sumaPositivos);
        System.out.println("La suma de los negativos es: " + sumaNegativos);

        
    }
}


