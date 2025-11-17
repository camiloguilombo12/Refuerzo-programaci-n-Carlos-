package Poo;

public class Persona {
    String nombre;
    int edad;
    String documento;

    public Persona(String nombre, int edad, String documento) {
        this.nombre = nombre;
        this.edad = edad;
        this.documento = documento;
    }

    public boolean esMayorDeEdad() {
        return edad >= 18;
    }

    public static void main(String[] args) {

        Persona p = new Persona("Juan", 18, "123456");

        System.out.println("Nombre: " + p.nombre);
        System.out.println("Edad: " + p.edad);
        System.out.println("Documento: " + p.documento);

        if (p.esMayorDeEdad()) {
            System.out.println("La persona es mayor de edad");
        } else {
            System.out.println("La persona es menor de edad");
        }
    }
}
