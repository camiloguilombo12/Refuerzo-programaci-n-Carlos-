import java.util.Scanner;

public class NumerosPrimos {

    static boolean esPrimo(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("INGRESAR DOS NUMEROS PARA TENER UN RANGO ENTRE ELLOS");
        System.out.println("ingrese el primer numero");
        int numero1 = scanner.nextInt();
        System.out.println("ingrese el segundo numero");
        int numero2 = scanner.nextInt();

        int inicio = Math.min(numero1, numero2);
        int fin = Math.max(numero1, numero2);

        System.out.print("Números primos del " + inicio + " al " + fin + ": ");
        boolean encontrado = false;
        for (int n = Math.max(2, inicio); n <= fin; n++) {
            if (esPrimo(n)) {
                System.out.print(n + " ");
                encontrado = true;
            }
        }
        if (!encontrado) System.out.print("no hay números primos en este rango");
        System.out.println();

        scanner.close();
    }
}