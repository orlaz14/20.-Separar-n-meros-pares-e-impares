import java.util.Scanner;

public class Ejercicio20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[20];
        int[] pares = new int[20];
        int[] impares = new int[20];

        int cantidadPares = 0;
        int cantidadImpares = 0;

        for (int i = 0; i < 20; i++) {
            System.out.print("Ingrese el numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        for (int i = 0; i < 20; i++) {
            if (numeros[i] % 2 == 0) {
                pares[cantidadPares] = numeros[i];
                cantidadPares++;
            } else {
                impares[cantidadImpares] = numeros[i];
                cantidadImpares++;
            }
        }

        System.out.println("Numeros pares:");

        for (int i = 0; i < cantidadPares; i++) {
            System.out.print(pares[i] + " ");
        }

        System.out.println("\nNumeros impares:");

        for (int i = 0; i < cantidadImpares; i++) {
            System.out.print(impares[i] + " ");
        }

        sc.close();
    }
}