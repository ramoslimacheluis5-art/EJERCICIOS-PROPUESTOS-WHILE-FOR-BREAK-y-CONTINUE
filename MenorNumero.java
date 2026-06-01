import java.util.Scanner;
public class MenorNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num, menor = Integer.MAX_VALUE;
        System.out.println("Ingrese números (0 para terminar):");
        while ((num = sc.nextInt()) != 0) {
            if (num < menor) menor = num;
        }
        if (menor != Integer.MAX_VALUE) System.out.println("El menor es: " + menor);
    }
}