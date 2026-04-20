package ni.edu.uam.Ejercicios.Invertir_Arreglo;

public class Main {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 3, 4};

        int[] numeros_invertido = new int[4];

        int i = 3;

        for (int e : numeros) {
            numeros_invertido[i] = e;
            i--;
        }

        System.out.print("[");
        for (int f = 0; f < numeros_invertido.length; f++) {
            if (f > 0) {
                System.out.print(", ");
            }
            System.out.print(numeros_invertido[f]);
        }
        System.out.print("]");
    }
}
