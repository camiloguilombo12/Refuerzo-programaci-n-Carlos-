package RazonamientoLogica;

import java.util.ArrayList;

class Tarea {
    String nombre;
    String prioridad;
    boolean completada;

    public Tarea(String nombre, String prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.completada = false;
    }

    public void completar() {
        this.completada = true;
    }
}

class Planificador {
    ArrayList<Tarea> lista = new ArrayList<>();

    public void agregarTarea(Tarea t) {
        lista.add(t);
    }

    public void completarTarea(int index) {
        if (index >= 0 && index < lista.size()) {
            lista.get(index).completar();
        }
    }

    public void mostrarPendientes() {
        System.out.println("Tareas pendientes:");
        for (Tarea t : lista) {
            if (!t.completada) {
                System.out.println("- " + t.nombre + " (prioridad: " + t.prioridad + ")");
            }
        }
    }

    public void mostrarCompletadas() {
        System.out.println("Tareas completadas:");
        for (Tarea t : lista) {
            if (t.completada) {
                System.out.println("- " + t.nombre + " (prioridad: " + t.prioridad + ")");
            }
        }
    }
}

public class MainPlanificador {

    public static void main(String[] args) {
        Planificador p = new Planificador();

        p.agregarTarea(new Tarea("Estudiar", "Alta"));
        p.agregarTarea(new Tarea("Limpiar cuarto", "Media"));
        p.agregarTarea(new Tarea("Jugar videojuegos", "Baja"));

        p.completarTarea(2);

        p.mostrarPendientes();
        System.out.println("-------------------------");
        p.mostrarCompletadas();
    }
}

