import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número: ");
        double temperatura = sc.nextInt();

        if (temperatura < 10) {
            System.out.println("Está el clima frío");
        } else if (temperatura >= 10 && temperatura <= 30) {
            System.out.println("Está el clima templado");
        } else if (temperatura >= 30) {
            System.out.println("El clima es caluroso");
        }
    }
}