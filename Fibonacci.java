import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        int n = 10; // Cantidad de términos que queremos ver
        int a = 0, b = 1;
        int i = 0;
        
        System.out.println("Los primeros " + n + " términos de Fibonacci:");
        
        while (i < n) {
            System.out.print(a + " ");
            
            // Lógica para calcular el siguiente número
            int temp = a;
            a = b;
            b = temp + b;
            
            i++;
        }