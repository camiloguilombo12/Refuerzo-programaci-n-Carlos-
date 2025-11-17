package Poo;

class Animal {
    public void hacerSonido() {
        System.out.println("El animal hace un sonido");
    }
}

class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El perro hace Guau guau");
    }
}

class Gato extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("El gato hace Miaauuuuu");
    }
}

public class Ejecutar {
    public static void main(String[] args) {

        Animal Perro = new Perro();
        Animal Gato = new Gato();

        Perro.hacerSonido();
        Gato.hacerSonido(); 
    }
}
