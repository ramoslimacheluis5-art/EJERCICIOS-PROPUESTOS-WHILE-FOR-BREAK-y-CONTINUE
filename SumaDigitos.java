import java.util.Scanner;
public class SumaDigitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int n = sc.nextInt();
        int suma = 0;
        while (n != 0) {
            suma += n % 10; // Obtiene el último dígito
            n /= 10;        // Elimina el último dígito
        }
        System.out.println("Suma: " + suma);
    }
}