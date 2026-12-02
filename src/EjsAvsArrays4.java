import java.util.Random;
import java.util.Scanner;

public class EjsAvsArrays4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int n;
        System.out.println("Dame la longitud de la contraseña");
        n = sc.nextInt();

        int[] combiSecreta = new int[n];

        for (int i = 0; i < combiSecreta.length; i++) {
            combiSecreta[i] = random.nextInt(6) +1;
        /*    System.out.print(combiSecreta[i] + " ");
        esto nos permite visualizar la contraseña generada para las pruebas */
        }

        int[] intento = new int[n];

        boolean combiAcertada = false;

        do {
            System.out.println("Introduce la contraseña");
            for (int i = 0; i < n; i++) {
                intento[i] = sc.nextInt();
            }

            combiAcertada = true;

            for (int i = 0; i < n; i++) {
                if (intento[i] > combiSecreta[i]) {
                    System.out.println("La posición " + i + " es mayor");
                    combiAcertada = false;
                } else if (intento[i] < combiSecreta[i]) {
                    System.out.println("La posición " + i + " es menor");
                    combiAcertada = false;
                } else {
                    System.out.println("La posición " + i + " coincide");
                }
            }
        }while (!combiAcertada);
            System.out.println("Enhorabuena, has acertado la contraseña");
    }
}
