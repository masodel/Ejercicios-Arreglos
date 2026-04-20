package ni.edu.uam.Ejercicios.Numero_Mayor;

public class Main {
    public static void main(String[] args) {
        int[] numeros = {3, 8, 2, 15, 7};

        int mayor = 0;

        for (int e : numeros){
            if (mayor < e) {mayor = e;}
        }

        System.out.println("El mayor es: " + mayor);
    }
}
