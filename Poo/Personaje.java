package Poo;

import java.util.Scanner;

public class Personaje {
    String nombre;
    int vida = 100;
    int poder;

    public Personaje(String nombre, int poder) {
        this.nombre = nombre;
        this.poder = poder;
    }

    public void atacar(Personaje enemigo) {
        enemigo.vida -= poder;
        if (enemigo.vida < 0) enemigo.vida = 0;
        System.out.println(nombre + " ataca a " + enemigo.nombre + " y baja su vida a " + enemigo.vida);
    }

    public boolean vivo() {
        return vida > 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Personaje p1 = new Personaje("Guerrero", 10);
        Personaje p2 = new Personaje("Mago", 12);

        System.out.println("JUEGO DE ATAQUES");

        while (p1.vivo() && p2.vivo()) {

            System.out.println("¿Quien ataca?");
            System.out.println("1. Guerrero");
            System.out.println("2. Mago");
            System.out.print("Elige: ");
            int opcion = sc.nextInt();

            if (opcion == 1) {
                p1.atacar(p2);
            } else if (opcion == 2) {
                p2.atacar(p1);
            } else {
                System.out.println("Opcion invalida");
            }
        }

        System.out.println("BATALLA TERMINADA!");
        if (p1.vivo()) {
            System.out.println("Ganador: " + p1.nombre);
        } else {
            System.out.println("Ganador: " + p2.nombre);
        }
    }
}

