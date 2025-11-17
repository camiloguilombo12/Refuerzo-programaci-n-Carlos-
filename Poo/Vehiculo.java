package Poo;

public class Vehiculo {
    String marca;
    String modelo;
    int velocidad;

    public Vehiculo(String marca, String modelo, int velocidad) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = velocidad;
    }

    public void acelerar(int aceleracion) {
        velocidad += aceleracion;
    }

    public void frenar(int desaceleracion) {
        velocidad -= desaceleracion;
        if (velocidad < 0) {
            velocidad = 0;
        }
    }

    public static void main(String[] args) {
        Vehiculo v = new Vehiculo("Toyota", "Corolla", 0);

        System.out.println("Marca: " + v.marca);
        System.out.println("Modelo: " + v.modelo);
        System.out.println("Velocidad inicial: " + v.velocidad);

        v.acelerar(50);
        System.out.println("Velocidad despues de acelerar: " + v.velocidad);

        v.frenar(20);
        System.out.println("Velocidad despues de frenar: " + v.velocidad);
    }
}
