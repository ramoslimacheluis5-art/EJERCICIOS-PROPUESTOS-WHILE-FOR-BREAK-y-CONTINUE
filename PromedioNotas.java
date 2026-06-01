import java.util.Scanner;
public class PromedioNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nota, suma = 0;
        int contador = 0;
        while (true) {
            System.out.print("Ingrese nota (-1 para salir): ");
            nota = sc.nextDouble();
            if (nota == -1) break;
            suma += nota;
            contador++;
        }
        if (contador > 0) System.out.println("Promedio: " + (suma / contador));
    }
}