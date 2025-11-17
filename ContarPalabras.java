import java.util.Scanner;

public class ContarPalabras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese una oracion: ");
        String oracion = sc.nextLine();

        String[] palabras = oracion.split(" ");
        int cantidad = 0;
        int totalLetras = 0;

        for (int i = 0; i < palabras.length; i++) {
            if (!palabras[i].equals("")) {
                cantidad++;
                totalLetras += palabras[i].length();
            }
        }

        double promedio = (double) totalLetras / cantidad;

        System.out.println("Cantidad de palabras: " + cantidad);
        System.out.println("Longitud promedio: " + promedio);
    }
}
