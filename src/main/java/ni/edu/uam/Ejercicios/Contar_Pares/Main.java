package ni.edu.uam.Ejercicios.Contar_Pares;

public class Main {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4, 5, 6};

        int contador = 0;

        for (int e : numeros){
            if (e % 2 == 0) {contador++;}
        }

        System.out.println("Hay " + contador + " numeros pares");
    }
}
