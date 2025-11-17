import java.util.Scanner;

public class PromedioNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("ingresar la cantidad de  notas que quieres promediar");
        int nNotas = sc.nextInt();
        double suma=0;
        double promedio=0;
        double[] notas = new double[nNotas];
        

        for (int i = 0; i < nNotas; i++) {
           System.out.println("ingrese nota");
           double nota = sc.nextDouble();
            suma += nota;
            notas[i] = nota;
          
        }
        
        promedio=suma/nNotas;
        System.out.println("el promedio general de las notas es "+ promedio);
        
        int contar = 0;
        for (double n:notas)
        {
            if(n>promedio){
                contar++;
            }
        }
        
        System.out.println("Cantidad de notas mayores al promedio: " + contar);

    }
    
}
