package Poo;

public class Estudiante {
    String nombre;
    String programa;
    double[] calificaciones;

    public Estudiante(String nombre, String programa, double[] calificaciones) {
        this.nombre = nombre;
        this.programa = programa;
        this.calificaciones = calificaciones;
    }

    public double calcularPromedio() {
        double suma = 0;
        for (int i = 0; i < calificaciones.length; i++) {
            suma += calificaciones[i];
        }
        return suma / calificaciones.length;
    }

    public boolean aprobo() {
        return calcularPromedio() >= 3.0;  
    }

    public static void main(String[] args) {
        double[] notas = { 4.0, 3.5, 2.8, 5.0 };

        Estudiante e = new Estudiante("Juan", "ADSO", notas);

        System.out.println("Nombre: " + e.nombre);
        System.out.println("Programa: " + e.programa);
        System.out.println("Promedio: " + e.calcularPromedio());

        if (e.aprobo()) {
            System.out.println("El estudiante aprobo");
        } else {
            System.out.println("El estudiante no aprobo");
        }
    }
}
