package ejercicio_3;

import java.util.Scanner;

public class Ejercicio3 {




    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Introduce un número real:");
        double numero = teclado.nextDouble();

        double maximo = numero;
        double minimo = numero;

        for (int i = 1; i < 10; i++) {
            System.out.println("Introduce un número real:");
            numero = teclado.nextDouble();

            if (numero > maximo) {
                maximo = numero;
            }

            if (numero < minimo) {
                minimo = numero;
            }
        }

        System.out.println("El máximo es: " + maximo);
        System.out.println("El mínimo es: " + minimo);

       
    }
}


