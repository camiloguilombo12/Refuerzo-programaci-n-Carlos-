package RazonamientoLogica;
import java.util.Random;

public class SistemaColas {

    public static void main(String[] args) {

        Random random = new Random();
        int numeroClientes = 5;

        int tiempoTotal = 0;

        System.out.println("Simulacion de cola");
        System.out.println("-----------------------------------");

        for (int i = 1; i <= numeroClientes; i++) {
            int tiempoAtencion = random.nextInt(10) + 5; 
            System.out.println("Cliente " + i + " atendido en " + tiempoAtencion + " minutos");

            tiempoTotal += tiempoAtencion;
        }

        double promedio = (double) tiempoTotal / numeroClientes;

        System.out.println("");
        System.out.println("Tiempo total de espera: " + tiempoTotal + " minutos");
        System.out.println("Promedio por cliente: " + promedio + " minutos");
    }
}

