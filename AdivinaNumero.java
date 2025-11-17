import java.util.Scanner;

public class AdivinaNumero {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int numeroSecreto = (int) (Math.random() * 50) + 1;
        int intento = 0;
        
        System.out.println("Adivina el numero que esta entre el 1 y el 50");

        while (intento != numeroSecreto) {
            System.out.print("Ingresa tu número: ");
            intento = sc.nextInt();
            
            if (intento < numeroSecreto) {
                System.out.println("mas alto");
            } else if (intento > numeroSecreto) {
                System.out.println("mas bajo");
            } else {
                System.out.println("NUMERO ENCONTRADO ->" + numeroSecreto);
            }
        }
        
        sc.close();
    }
}
