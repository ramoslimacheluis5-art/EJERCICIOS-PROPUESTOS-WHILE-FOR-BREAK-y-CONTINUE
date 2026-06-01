import java.util.Scanner;
public class DecimalABinario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese número decimal: ");
        int n = sc.nextInt();
        String binario = "";
        while (n > 0) {
            binario = (n % 2) + binario;
            n /= 2;
        }
        System.out.println("Binario: " + binario);
    }
}