package ni.edu.uam.Ejercicios.Eliminar_duplicados;

public class Main {
    public static void main(String[] args) {
        int[] numeros = {1, 2, 2, 3, 4, 4, 5};

        int[] unicos = new int[numeros.length];
        int contador = 0;

        for (int i = 0; i < numeros.length; i++) {

            boolean repetido = false;

            for (int j = 0; j < contador; j++) {
                if (numeros[i] == unicos[j]) {
                    repetido = true;
                    break;
                }
            }

            if (!repetido) {
                unicos[contador] = numeros[i];
                contador++;
            }
        }

        System.out.print("[");
        for (int i = 0; i < contador; i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(unicos[i]);
        }
        System.out.println("]");
    }
}
