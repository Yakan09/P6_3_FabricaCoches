public class Coche{
    
    String matricula = "";
    String marca = "SEAT";
    String modelo = "ALTEA";
    String color = "Blanco";
    boolean techoSolar = true; //True sera si lleva techo solar false sera si no lleva
    double kilometros = 0;
    int numPuertas = 5; //Por defecto sera 3 puertas
    int numPlazas = 7; //Por defecto sera 5



    public Coche() {
        this.matricula = null;
    }

    public Coche(String matricula) {
        this.matricula = matricula;
    }

    public Coche(String marca, String modelo, String color) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
    }
}