package RazonamientoLogica;
import java.util.Random;
import java.util.Scanner;

public class Ahorcado {

    public static void main(String[] args) {

        String[] palabras = { "java", "carro", "casa", "perro", "codigo" };

        Random random = new Random();
        String palabra = palabras[random.nextInt(palabras.length)];

        char[] progreso = new char[palabra.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }

        int intentos = 6;
        Scanner sc = new Scanner(System.in);

        System.out.println("Juego del ahorcado");
        System.out.println("----------------------------------");

        while (intentos > 0) {
            System.out.println("Palabra: " + new String(progreso));
            System.out.println("Intentos restantes: " + intentos);
            System.out.print("Ingresa una letra: ");
            char letra = sc.next().charAt(0);

            boolean encontrada = false;

            for (int i = 0; i < palabra.length(); i++) {
                if (palabra.charAt(i) == letra) {
                    progreso[i] = letra;
                    encontrada = true;
                }
            }

            if (!encontrada) {
                intentos--;
                System.out.println("La letra no esta");
            }

            if (new String(progreso).equals(palabra)) {
                System.out.println("Ganaste! La palabra era: " + palabra);
                return;
            }

            System.out.println("");
        }

        System.out.println("Perdiste. La palabra era: " + palabra);
        sc.close();
    }
}
