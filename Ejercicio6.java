package ejercicio_6;


import java.util.Scanner;


public class Ejercicio6 {


    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int N, M;

        // Pedimos los dos valores
        System.out.print("Introduce el valor de N: ");
        N = teclado.nextInt();

        System.out.print("Introduce el valor de M: ");
        M = teclado.nextInt();

        // Mostramos M tantas veces como indique N
        for (int i = 0; i < N; i++) {

            System.out.println(M);

        }
    }
}
     
        
        
        
        
        
        
        
   


