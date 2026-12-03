import java.util.Scanner;

public class EjsAvsArrays8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Leer y almacenar n números enteros en una tabla, a partir de la que se construirán otras dos tablas con los elementos con valores pares e impares.
        System.out.print("Dime cuántos valores vas a querer probar  ");
        int n = sc.nextInt();

        int[] numeros = new int[n];
        int[] pares = new int[n];
        int[] impares = new int[n];

        for (int i = 0; i < numeros.length; i++){
            System.out.print("Dame los números que quieres probar  ");
            numeros[i] = sc.nextInt();
        }
        int contadorPares = 0;
        int contadorImpares = 0;

        for (int i = 0; i < numeros.length; i++){
            if (numeros[i] % 2 == 1){
                impares[contadorImpares] = numeros[i];
                contadorImpares++;
            }else {
                pares[contadorPares] = numeros[i];
                contadorPares++;
            }
        }
        System.out.print("Los números pares son: ");
        for (int i = 0; i < contadorPares; i++){
            System.out.print(pares[i] + " ");
        }
        System.out.println();
        System.out.print("Los números impares son: ");
        for (int i = 0; i < contadorImpares; i++){
            System.out.print(impares[i] + " ");
        }
    }
}
