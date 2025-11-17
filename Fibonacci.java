import java.util.Scanner;

public class Fibonacci {

    static void fibonacci(int n) {
        int a = 0;
        int b = 1;

        System.out.print("Serie de Fibonacci hasta la cantidad " + n + ": ");
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int siguiente = a + b;
            a = b;
            b = siguiente;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("INGRESAR UN NUMERO PARA CALCULAR SU SERIE DE FIBONACCI: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("tiene que ingresar un numero mayor a 1 ");
        } else {
            fibonacci(n);
        }

        scanner.close();
    }
}