import java.util.Scanner;

public class EjAvArrays2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numerosFav = {4, 23, 24, 35, 41};

        int indice;
        int auxiliar = numerosFav.length;

        while (auxiliar > 0) {
            System.out.println("Dime el índice que quieres eliminar (negativo para salir):");
            indice = sc.nextInt();

            if (indice < 0) {
                break;
            }
            if (indice >= 0 && indice < auxiliar) {

                for (int i = indice; i < auxiliar - 1; i++) {
                    numerosFav[i] = numerosFav[i + 1];
                }
                auxiliar--;
                System.out.println("Elemento eliminado correctamente.");
            } else {
                System.out.println("Índice no válido. Inténtalo de nuevo.");
            }
        }
        System.out.println("Los números favoritos que quedan son:");

        for (int i = 0; i < auxiliar; i++) {
            System.out.print(numerosFav[i] + " ");
        }
        sc.close();
    }
}