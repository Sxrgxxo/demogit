import java.util.Random;

public class DescargaAlmacen {
    public static void main(String[] args) {
        int stock = 100;
        int extracciones = 0;
        Random random = new Random();

        System.out.println("Iniciando descarga del almacén...");
        System.out.println("Stock inicial: " + stock);

        while (stock >= 10) {
            int cantidadDescarga = random.nextInt(11) + 5; // Genera un número entre 5 y 15
            stock -= cantidadDescarga;
            extracciones++;
            System.out.println("Extracción " + extracciones + ": se retiraron " + cantidadDescarga + " unidades. Stock actual: " + stock);
        }

        System.out.println("\nEl stock es menor a 10 (" + stock + "). Descarga finalizada.");
        System.out.println("Total de extracciones realizadas: " + extracciones);
    }
}
