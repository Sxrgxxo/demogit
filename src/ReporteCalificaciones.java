import java.util.Arrays;

public class ReporteCalificaciones {
    public static void main(String[] args) {
        // Initialized parallel arrays
        String[] nombres = {"Juan Perez", "Maria Gomez", "Pedro Lopez", "Ana Martinez"};
        double[] notas1 = {85.0, 90.0, 75.0, 95.0};
        double[] notas2 = {80.0, 92.0, 70.0, 98.0};
        double[] notas3 = {88.0, 85.0, 78.0, 92.0};

        // Create copies of the arrays
        String[] nombresCopia = Arrays.copyOf(nombres, nombres.length);
        double[] notas1Copia = Arrays.copyOf(notas1, notas1.length);
        double[] notas2Copia = Arrays.copyOf(notas2, notas2.length);
        double[] notas3Copia = Arrays.copyOf(notas3, notas3.length);

        // Variables for calculations
        double sumaTotalPromedios = 0;
        int cantidadAlumnos = nombresCopia.length;

        // StringBuilder for the ASCII report
        StringBuilder sb = new StringBuilder();

        // Header
        sb.append("--------------------------------------------------------------\n");
        sb.append("                   REPORTE DE CALIFICACIONES                  \n");
        sb.append("--------------------------------------------------------------\n");
        sb.append(String.format("| %-20s | %-8s | %-8s | %-8s | %-8s |\n", "NOMBRE", "NOTA 1", "NOTA 2", "NOTA 3", "PROMEDIO"));
        sb.append("--------------------------------------------------------------\n");

        // Processing data from copies
        for (int i = 0; i < cantidadAlumnos; i++) {
            double promedioAlumno = (notas1Copia[i] + notas2Copia[i] + notas3Copia[i]) / 3.0;
            sumaTotalPromedios += promedioAlumno;

            // Append row to StringBuilder
            sb.append(String.format("| %-20s | %-8.1f | %-8.1f | %-8.1f | %-8.1f |\n",
                nombresCopia[i], notas1Copia[i], notas2Copia[i], notas3Copia[i], promedioAlumno));
        }

        // Footer
        sb.append("--------------------------------------------------------------\n");

        // Calculate class average
        double promedioGeneral = sumaTotalPromedios / cantidadAlumnos;

        // Append class average
        sb.append(String.format("PROMEDIO TOTAL DEL GRUPO: %.1f\n", promedioGeneral));

        // Print the report
        System.out.println(sb.toString());
    }
}
