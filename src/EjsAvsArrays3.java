import java.util.Random;
import java.util.Scanner;

public class EjsAvsArrays3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int[] inicial = new int[10];

        for (int i = 0; i < 10; i++){
            inicial[i] = random.nextInt(101);

        }
        for (int i = 0; i <= inicial.length; i++) {
            for (int j = 0; j <= inicial.length - i; j++) {

                if (inicial[j] > inicial[j + 1]) {
                    int aux = inicial[j];
                    inicial[j] = inicial[j + 1];
                    inicial[j + 1] = aux;
                }

            }
        }
    }
}