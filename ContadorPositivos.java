import java.util.Scanner;
public class ContadorPositivos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, contador = 0;
        System.out.println("Ingrese números (0 para terminar):");
        while ((n = sc.nextInt()) != 0) {
            if (n > 0) contador++;
        }
        System.out.println("Total positivos: " + contador);
    }
}