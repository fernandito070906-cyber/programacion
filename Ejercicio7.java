package ejercicio_7;

import java.util.Scanner;


public class Ejercicio7{


    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int P, Q;

        // Pedimos los dos valores
        System.out.print("Introduce el valor de P: ");
        P = teclado.nextInt();

        System.out.print("Introduce el valor de Q: ");
        Q = teclado.nextInt();

        // Mostramos los numeros desde P hasta Q
        for (int i = P; i <= Q; i++) {

            System.out.println(i);

        }

       
    }
}


