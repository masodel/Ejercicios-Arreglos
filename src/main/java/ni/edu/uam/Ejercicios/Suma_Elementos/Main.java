package ni.edu.uam.Ejercicios.Suma_Elementos;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[10];

        System.out.println("Ingrese 10 numeros para sumarlos: ");

        int numero;

        for (int i = 0; i < 10; i++){
            System.out.println("Ingrese la cifra #" + (i+1) + ": ");

            numero = sc.nextInt();

            numeros[i] = numero;
        }

        int suma = 0;

        for (int e : numeros){
            suma += e;
        }

        System.out.println("La suma de todos los numeros es: " + suma);
    }
}
