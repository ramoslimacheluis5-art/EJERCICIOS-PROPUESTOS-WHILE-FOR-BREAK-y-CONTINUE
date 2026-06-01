import java.util.Scanner;
public class ValidacionPassword {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String pass = "";
        while (!pass.equals("12345")) {
            System.out.print("Ingrese contraseña: ");
            pass = sc.next();
        }
        System.out.println("Acceso concedido");
    }
}