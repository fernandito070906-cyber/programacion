package ejercicio_2;

import java.util.Scanner;

public class Ejercicio2 {



    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        double[] numeros = new double[10];
        double suma = 0;

        for (int i = 0; i < 10; i++) {
            System.out.println("Introduce un número real:");
            numeros[i] = teclado.nextDouble();
        }

        for (int i = 0; i < 10; i++) {
            suma = suma + numeros[i];
        }

        System.out.println("La suma de todos los números es: " + suma);

       
    
}
}

