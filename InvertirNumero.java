import java.util.Scanner;
public class InvertirNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese número a invertir: ");
        int n = sc.nextInt();
        int invertido = 0;
        while (n != 0) {
            invertido = (invertido * 10) + (n % 10);
            n /= 10;
        }
        System.out.println("Invertido: " + invertido);
    }
}