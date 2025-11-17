package Poo;

abstract class Figura {
    public abstract double calcularArea();
}


class Cuadrado extends Figura {
    double lado;

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }
}


class Circulo extends Figura {
    double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}


class Triangulo extends Figura {
    double base;
    double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }
}


public class MainFiguras {
    public static void main(String[] args) {

        Figura f1 = new Cuadrado(5);
        Figura f2 = new Circulo(3);
        Figura f3 = new Triangulo(4, 6);

        System.out.println("Area del cuadrado: " + f1.calcularArea());
        System.out.println("Area del circulo: " + f2.calcularArea());
        System.out.println("Area del triangulo: " + f3.calcularArea());
    }
}
