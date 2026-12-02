package ejercicio_5;


import java.util.Scanner;

public class Ejercicio5 {


    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        // Creamos un array para guardar 20 numeros reales
        double[] numeros = new double[20];

        double suma = 0;
        double media;

        // Pedimos los 20 numeros
        for (int i = 0; i < 20; i++) {

            System.out.print("Introduce el numero " + (i + 1) + ": ");
            numeros[i] = teclado.nextDouble();

        }

        // Recorremos el array y sumamos los numeros
        for (int i = 0; i < 20; i++) {

            suma = suma + numeros[i];

        }

        // Calculamos la media
        media = suma / 20;

        // Mostramos el resultado
        System.out.println("La suma de los numeros es: " + suma);
        System.out.println("La media es: " + media);

        
    }
}


