import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ArchivoPlano {

    // =========================
    // GUARDAR HUMEDAL
    // =========================
    public static void guardarHumedal(Humedal h) {

        try {

            PrintWriter writer =
                    new PrintWriter(new FileWriter("humedal.txt"));

            writer.println(
                    h.getNombre() + "," +
                    h.getUbicacion() + "," +
                    h.getArea() + "," +
                    h.getTipo() + "," +
                    h.getNivelContaminacion() + "," +
                    h.getTemperaturaPromedio()
            );

            writer.close();

            System.out.println("Humedal guardado.");

        } catch (IOException e) {
            System.out.println("Error al guardar humedal.");
        }
    }

    // =========================
    // GUARDAR ESPECIES
    // =========================
    public static void guardarEspecies(Humedal h) {

        try {

            PrintWriter writer =
                    new PrintWriter(new FileWriter("especies.txt"));

            for (Especimen e : h.getEspecies()) {

                writer.println(
                        e.getClass().getSimpleName() + "," +
                        e.getNombre()
                );
            }

            writer.close();

            System.out.println("Especies guardadas.");

        } catch (IOException e) {
            System.out.println("Error al guardar especies.");
        }
    }

    // =========================
    // CARGAR HUMEDAL
    // =========================
    public static Humedal cargarHumedal() {

        Humedal h = null;

        try {

            BufferedReader reader =
                    new BufferedReader(new FileReader("humedal.txt"));

            String linea = reader.readLine();

            String[] datos = linea.split(",");

            String nombre = datos[0];
            String ubicacion = datos[1];
            double area = Double.parseDouble(datos[2]);
            String tipo = datos[3];
            double contaminacion = Double.parseDouble(datos[4]);
            double temperatura = Double.parseDouble(datos[5]);

            h = new Humedal(
                    nombre,
                    ubicacion,
                    area,
                    tipo,
                    contaminacion,
                    temperatura
            );

            reader.close();

        } catch (IOException e) {
            System.out.println("Error al cargar humedal.");
        }

        return h;
    }
}