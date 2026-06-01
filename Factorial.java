import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int num = sc.nextInt();
        long res = 1; // Usamos long para números grandes
        while (num > 0) {
            res *= num;
            num--;
        }
        System.out.println("El factorial es: " + res);
    }
}