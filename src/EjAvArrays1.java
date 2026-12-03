import java.util.Scanner;

public class EjAvArrays1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        int numero;
        int sumaPositivos = 0;
        int sumaNegativos = 0;
        int contadorPositivos = 0;
        int contadorNegativos = 0;
        int contadorCeros = 0;

        System.out.println("¿Cuántos números vas a meter?");
        n = sc.nextInt();

        int[] numeros = new int[n];

        for (int i = 0; i < n; i++){
            System.out.println("Introduce un número");
            numero = sc.nextInt();
            numeros[i] = numero;
        }

        for (int i = 0; i < numeros.length; i++){
            if (numeros[i] > 0){
                contadorPositivos ++;
                sumaPositivos += numeros[i];
            }else if (numeros[i] < 0){
                contadorNegativos ++;
                sumaNegativos += numeros[i];
            } else {
                contadorCeros ++;
            }
        }
        if (contadorPositivos > 0){
            System.out.println("La media de los números positivos es: " + (sumaPositivos / (double) contadorPositivos) );
        } else {
            System.out.println("No se han introducido números positivos");
        }
        if (contadorNegativos > 0) {
            System.out.println("La media de los números negativos es: " + sumaNegativos / (double) contadorNegativos);
        }else {
            System.out.println("No se han introducido números negativos");
        }
        System.out.println("El total de ceros es: " + contadorCeros);
    }
}
