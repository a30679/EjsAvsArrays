import java.util.Scanner;

public class EjAvsArrays6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] serie1 = new int [6];


        for (int i = 0; i < serie1.length; i++) {
            System.out.println("Dame el primer entero");
            serie1[i] = sc.nextInt();
        }

        for (int i = 0; i < serie1.length -1; i++) {
            for (int j = 0; j < serie1.length - 1; j++) {
                if (serie1[j] > serie1[j + 1]) {
                    int auxiliar = serie1[j];
                    serie1[j] = serie1[j + 1];
                    serie1[j + 1] = auxiliar;
                }
            }
        }
        for (int i = 0; i < serie1.length; i++) {
            System.out.print(serie1[i] + " ");
        }
        System.out.println("Vamos con la segunda serie");

        int [] serie2 = new int [6];


        for (int i = 0; i < serie2.length; i++) {
            System.out.println("Dame el primer entero");
            serie2[i] = sc.nextInt();
        }

        for (int i = 0; i < serie2.length -1; i++) {
            for (int j = 0; j < serie2.length - 1; j++) {
                if (serie2[j] > serie2[j + 1]) {
                    int auxiliar = serie2[j];
                    serie2[j] = serie2[j + 1];
                    serie2[j + 1] = auxiliar;
                }
            }
        }
        for (int i = 0; i < serie2.length; i++) {
            System.out.print(serie2[i] + " ");
        }
        System.out.println();

        int [] serie3 = new int [12];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < serie1.length && j < serie2.length){
            if(serie1[i] <= serie2[j]){
                serie3[k]=serie1[i];
                i++;
            }else {
                serie3[k]=serie2[j];
                j++;
            }
            k++;
        }
        while (i < serie1.length){
            serie3[k] = serie1[i];
            i++;
            k++;
        }
        while (j < serie2.length){
            serie3[k] = serie2[j];
            j++;
            k++;
        }

        System.out.println("La tabla final ordenada es: ");

        for (int x = 0; x < serie3.length; x++){
            System.out.print(serie3[x] + " ");
        }
    }
}