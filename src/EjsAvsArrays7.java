import java.util.Scanner;

public class EjsAvsArrays7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] notas1ev = new int [5];
        int[] notas2ev = new int [5];
        int[] notas3ev = new int [5];
        int[] notasTot = new int [15];

        for (int i = 0; i < notas1ev.length; i++){
            System.out.println("Dame las notas de la 1ª Evaluacion del alumno " + (i +1));
            notas1ev[i] = sc.nextInt();
        }
        for (int i = 0; i < notas2ev.length; i++){
            System.out.println("Dame las notas de la 2ª Evaluacion del alumno " + (i +1));
            notas2ev[i] = sc.nextInt();
        }
        for (int i = 0; i < notas3ev.length; i++){
            System.out.println("Dame las notas de la 3ª Evaluacion del alumno " + (i +1));
            notas3ev[i] = sc.nextInt();
        }

        int suma1ev = 0;
        double media1ev = 0;

        for (int i = 0; i < notas1ev.length; i++){
            suma1ev += notas1ev[i];
        }
        media1ev = (double) suma1ev/notas1ev.length;

        int suma2ev = 0;
        double media2ev = 0;

        for (int i = 0; i < notas2ev.length; i++){
            suma2ev += notas2ev[i];
        }
        media2ev = (double) suma2ev/notas2ev.length;
        int suma3ev = 0;
        double media3ev = 0;

        for (int i = 0; i < notas3ev.length; i++){
            suma3ev += notas3ev[i];
        }
        media3ev = (double) suma3ev/notas3ev.length;

        System.out.println("La media de la 1ªev es: " + (media1ev));
        System.out.println("La media de la 2ªev es: " + (media2ev));
        System.out.println("La media de la 3ªev es: " + (media3ev));

        System.out.println("Dime de qué alumno quieres ver la nota media");
        int pos = sc.nextInt();

        double mediaAlumno = ((notas1ev[pos -1 ] + notas2ev[pos -1 ] + notas3ev[pos -1]) / 3.0);


        System.out.println("La nota media del alumno " + pos + " es de: " + mediaAlumno);

    }
}
