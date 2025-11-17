package RazonamientoLogica;

import java.util.Scanner;

public class NumerosAmigos {

    public static int sumaDivisores(int num) {
        int suma = 0;
        for (int i = 1; i <= num / 2; i++) { 
            if (num % i == 0) {
                suma += i;
            }
        }
        return suma;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite el primer numero: ");
        int num1 = sc.nextInt();

        System.out.print("Digite el segundo numero: ");
        int num2 = sc.nextInt();

        int suma1 = sumaDivisores(num1);
        int suma2 = sumaDivisores(num2);

        if (suma1 == num2 && suma2 == num1) {
            System.out.println(num1 + " y " + num2 + " son numeros amigos.");
        } else {
            System.out.println(num1 + " y " + num2 + " no son amigos.");
        }

        sc.close();
    }
}
