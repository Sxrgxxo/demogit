public class BucleSuma {
    public static void main(String[] args) {
        int suma = 0;
        int numeroDetencion = 0;

        for (int i = 1; i <= 50; i++) {
            if (i % 3 == 0) {
                continue;
            }

            suma += i;

            if (suma > 100) {
                numeroDetencion = i;
                break;
            }
        }

        System.out.println("El bucle se detuvo en el número: " + numeroDetencion);
        System.out.println("Suma total: " + suma);
    }
}
