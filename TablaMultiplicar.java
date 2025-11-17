import java.util.Scanner;

public class TablaMultiplicar {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("ingresar el numero de la tabla de multiplicar que necesites:");
        int tabla = sc.nextInt();
        System.out.println("TABLA DE MULTIPLICAR");
        

        for (int i = 1; i <= 10; i++){

            int multiplicacion = tabla * i;

            System.out.println(tabla + "x" + i +"=" + multiplicacion);
        }



    }
}
