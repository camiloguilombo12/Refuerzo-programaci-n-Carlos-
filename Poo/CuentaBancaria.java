package Poo;

public class CuentaBancaria {
    String titular;
    String numeroCuenta;
    double saldo;

    public CuentaBancaria(String titular, String numeroCuenta, double saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
        } else {
            System.out.println("Monto invalido para depositar.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
        } else {
            System.out.println("No es posible retirar esa cantidad.");
        }
    }

    public void mostrarSaldo() {
        System.out.println("Saldo actual: " + saldo);
    }

    public static void main(String[] args) {
        CuentaBancaria cuenta = new CuentaBancaria("Juan", "001cam", 5000);

        System.out.println("Titular: " + cuenta.titular);
        System.out.println("Numero de cuenta: " + cuenta.numeroCuenta);
        cuenta.mostrarSaldo();

        cuenta.depositar(200);
        cuenta.mostrarSaldo();

        cuenta.retirar(100);
        cuenta.mostrarSaldo();

    }
}
