import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class EdadExacta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ingrese su fecha de nacimiento");
        System.out.print("Dia: ");
        int dia = sc.nextInt();

        System.out.print("Mes: ");
        int mes = sc.nextInt();

        System.out.print("Año: ");
        int año = sc.nextInt();

        LocalDate nacimiento = LocalDate.of(año, mes, dia);
        LocalDate hoy = LocalDate.now();

        Period edad = Period.between(nacimiento, hoy);

        System.out.println("Tu edad exacta es: " + edad.getYears() + " años, " + edad.getMonths() + " meses y " + edad.getDays() + " días.");
    }
}
