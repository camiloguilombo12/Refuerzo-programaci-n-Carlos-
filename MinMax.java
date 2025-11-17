import java.util.Scanner;

public class MinMax {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("cantidad de numeros que quieres ingresar: ");
        int n = sc.nextInt();

        int num;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i = 1; i <= n; i++) {
            System.out.print("ingresar numero: ");
            num = sc.nextInt();

            if (num > max) {
                max = num;
            }

            if (num < min) {
                min = num;
            }
        }

        System.out.println("El numero mayor es: " + max);
        System.out.println("El numero menor es: " + min);
    }
}
