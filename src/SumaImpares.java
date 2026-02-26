public class SumaImpares {
    public static void main(String[] args) {
        int acumulador = 0;

        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                if (j % 2 != 0) {
                    acumulador += j;
                }
            }
        }

        System.out.println("El valor final del acumulador es: " + acumulador);
    }
}
