package Poo;

import java.util.ArrayList;

class Docente {
    String nombre;

    public Docente(String nombre) {
        this.nombre = nombre;
    }
}



class EstudianteCurso {
    String nombre;

    public EstudianteCurso(String nombre, String programa) {
        this.nombre = nombre;
    }

    public EstudianteCurso(String nombre) {
        this.nombre = nombre;
    }
}



class Curso {
    String nombreCurso;
    Docente docente;
    ArrayList<EstudianteCurso> estudiantes = new ArrayList<>();

    public Curso(String nombreCurso, Docente docente) {
        this.nombreCurso = nombreCurso;
        this.docente = docente;
    }

    public void agregarEstudiante(EstudianteCurso e) {
        estudiantes.add(e);
    }

    public void mostrarEstudiantes() {
        System.out.println("Curso: " + nombreCurso);
        System.out.println("Docente: " + docente.nombre);
        System.out.println("Listado de estudiantes:");

        for (EstudianteCurso e : estudiantes) {
            System.out.println("- " + e.nombre);
        }
    }
}

public class MainAcademico {
    public static void main(String[] args) {

        Docente d = new Docente("Carlos");

        Curso curso = new Curso("Programacion", d);

        curso.agregarEstudiante(new EstudianteCurso("camilo"));
        curso.agregarEstudiante(new EstudianteCurso("juan"));
        curso.agregarEstudiante(new EstudianteCurso("pablo"));

        curso.mostrarEstudiantes();
    }
}
