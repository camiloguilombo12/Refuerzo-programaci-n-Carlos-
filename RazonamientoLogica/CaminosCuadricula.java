package RazonamientoLogica;

public class CaminosCuadricula {

    public static int caminos(int n, int m) {
        if (n == 1 || m == 1) {
            return 1;
        }
        return caminos(n - 1, m) + caminos(n, m - 1);
    }

    public static void main(String[] args) {
        int filas = 3;
        int columnas = 3;

        int total = caminos(filas, columnas);

        System.out.println("Caminos posibles en una cuadricula " + filas + "x" + columnas + ": " + total);
    }
}
