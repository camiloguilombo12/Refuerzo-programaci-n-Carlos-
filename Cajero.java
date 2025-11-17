import java.util.Scanner;

public class Cajero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldo = 500000;
        int opcion = 0;

        while (opcion != 4) {
            System.out.println("CAJERO AUTOMATICO");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Salir");
            System.out.print("Elija una opcion: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                System.out.println("Su saldo actual es: " + saldo);

            } else if (opcion == 2) {
                System.out.print("Ingrese monto a depositar: ");
                double depocito = sc.nextDouble();
                saldo += depocito;
                System.out.println("Deposito exitoso, saldo total: " + saldo);

            } else if (opcion == 3) {
                System.out.print("Ingrese monto a retirar: ");
                double Retiro = sc.nextDouble();

                if (Retiro <= saldo) {
                    saldo -= Retiro;
                    System.out.println("Retiro exitoso. Nuevo saldo: " + saldo);
                } else {
                    System.out.println("Fondos insuficientes");
                }

            } else if (opcion == 4) {
                System.out.println("te saliste");
            } else {
                System.out.println("Opcion invalida");
            }
        }
    }
}
