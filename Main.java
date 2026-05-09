public class Main {

    public static void main(String[] args) {

        Humedal h = new Humedal(
                "La Babilla",
                "Cali",
                12.5,
                "Urbano",
                35.2,
                24.8
        );

        h.agregarEspecimen(new Ave("Garza"));
        h.agregarEspecimen(new Mamifero("Nutria"));
        h.agregarEspecimen(new Arbol("Guadua"));
        h.agregarEspecimen(new Arbol("Mangle")); 
        h.agregarEspecimen(new Ave("Patos silvestres"));
        
        ArchivoPlano.guardarHumedal(h);
        ArchivoPlano.guardarEspecies(h);

        Humedal cargado = ArchivoPlano.cargarHumedal();

System.out.println("Nombre: " + cargado.getNombre());
System.out.println("Contaminacion: " + cargado.getNivelContaminacion());
System.out.println("Temperatura: " + cargado.getTemperaturaPromedio());


System.out.println("=== ESPECIES DEL HUMEDAL ===");

for (Especimen e : h.getEspecies()) {
    System.out.println(
            e.getClass().getSimpleName() + ": " + e.getNombre()
    );
}
    }
}