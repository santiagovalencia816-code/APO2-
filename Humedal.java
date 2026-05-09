import java.util.ArrayList;

public class Humedal {

    private String nombre;
    private String ubicacion;
    private double area;
    private String tipo;

    private double nivelContaminacion;
    private double temperaturaPromedio;

    private ArrayList<Especimen> especies;

    public Humedal(String nombre,
                   String ubicacion,
                   double area,
                   String tipo,
                   double nivelContaminacion,
                   double temperaturaPromedio) {

        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.area = area;
        this.tipo = tipo;
        this.nivelContaminacion = nivelContaminacion;
        this.temperaturaPromedio = temperaturaPromedio;

        especies = new ArrayList<>();
    }

    public void agregarEspecimen(Especimen e) {
        especies.add(e);
    }

    public String getNombre() { return nombre; }
    public String getUbicacion() { return ubicacion; }
    public double getArea() { return area; }
    public String getTipo() { return tipo; }

    public double getNivelContaminacion() { return nivelContaminacion; }
    public double getTemperaturaPromedio() { return temperaturaPromedio; }

    public ArrayList<Especimen> getEspecies() {
        return especies;
    }
}