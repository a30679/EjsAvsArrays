import java.util.Scanner;

public class EjAvsArrays5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] puntuaciones = new int [8];


        for (int i = 0; i < 5; i++) {
            System.out.println("Dame la puntuación obtenida");
            puntuaciones[i] = sc.nextInt();
        }

        int contador = 5;

        for (int i = 0; i < 3; i++){
            System.out.println("Dame la puntuación del programador de exhibición (-1) si no hay más");
            int puntos = sc.nextInt();
            if (puntos == -1){
                break;
            }else {
                puntuaciones[contador] = puntos;
                contador ++;
            }
        }

        for (int i = 0; i < contador -1; i++) {
            for (int j = 0; j < contador - 1; j++) {
                if (puntuaciones[j] > puntuaciones[j + 1]) {
                    int auxiliar = puntuaciones[j];
                    puntuaciones[j] = puntuaciones[j + 1];
                    puntuaciones[j + 1] = auxiliar;
                }
            }
        }
        for (int i = 0; i < contador; i++) {
            System.out.print(puntuaciones[i] + " ");
        }
    }
}
