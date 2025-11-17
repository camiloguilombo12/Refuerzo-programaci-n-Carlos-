import java.util.Scanner;

public class ContraseñaSegura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean segura = false;

        while (!segura ){

        System.out.print("Digita tu contraseña: ");
        String clave = sc.nextLine();

        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneNumero = false;

        for (int i = 0; i < clave.length(); i++) {
            char c = clave.charAt(i);

            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            } else if (Character.isLowerCase(c)) {
                tieneMinuscula = true;
            } else if (Character.isDigit(c)) {
                tieneNumero = true;
            }
        }

        if (clave.length() >= 8 && tieneMayuscula && tieneMinuscula && tieneNumero) {
            System.out.println("Contraseña segura");
            segura = true; 
        } else {
            System.out.println("Contraseña insegura. Vuelve a digitar una contraseña que contenga mayusculas, minusculas, numeros y minimo 8 caracteres");
        }
    }

}
}
