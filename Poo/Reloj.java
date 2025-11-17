package Poo;

public class Reloj {
    int hora;
    int minuto;
    int segundo;

    public Reloj(int hora, int minuto, int segundo) {
        this.hora = hora;
        this.minuto = minuto;
        this.segundo = segundo;
    }

    public void incrementarSegundo() {
        segundo++;

        if (segundo == 60) {
            segundo = 0;
            minuto++;
        }

        if (minuto == 60) {
            minuto = 0;
            hora++;
        }

        if (hora == 24) {
            hora = 0;
        }
    }

    public void mostrarHora() {
        System.out.printf("%02d:%02d:%02d%n", hora, minuto, segundo);
    }

    public static void main(String[] args) throws InterruptedException {
        Reloj reloj = new Reloj(5, 12, 50);

        while (true) {
            reloj.mostrarHora();
            reloj.incrementarSegundo();
            Thread.sleep(1000); 
        }
    }
}

