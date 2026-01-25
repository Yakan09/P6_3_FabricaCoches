public class Coche {

    // Atributos
    private String matricula;     // null = sin matricular
    private String marca = "SEAT";
    private String modelo;
    private String color = "BLANCO";
    private boolean techoSolar = false;
    private int kilometros = 0;
    private int puertas = 3;
    private int plazas = 5;

    // ----- Constructores -----

    // Constructor por defecto
    public Coche() {
        this.matricula = null;
    }

    // Constructor con matrícula
    public Coche(String matricula) {
        this(); // reutiliza valores por defecto
        this.matricula = matricula;
    }

    // Constructor con marca, modelo y color
    public Coche(String marca, String modelo, String color) {
        this(); // reutiliza valores por defecto
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
    }

    // ----- Getters -----
    public String getMatricula() { return matricula; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getColor() { return color; }
    public boolean isTechoSolar() { return techoSolar; }
    public int getKilometros() { return kilometros; }
    public int getPuertas() { return puertas; }
    public int getPlazas() { return plazas; }

    // ----- Setters (con validaciones básicas) -----
    public void setMarca(String marca) {
        if (marca != null && !marca.isBlank()) this.marca = marca;
    }

    public void setModelo(String modelo) {
        if (modelo != null && !modelo.isBlank()) this.modelo = modelo;
    }

    public void setColor(String color) {
        if (color != null && !color.isBlank()) this.color = color;
    }

    public void setTechoSolar(boolean techoSolar) {
        this.techoSolar = techoSolar;
    }

    public void setKilometros(int kilometros) {
        if (kilometros >= 0) this.kilometros = kilometros;
    }

    public void setPuertas(int puertas) {
        if (puertas > 0) this.puertas = puertas;
    }

    public void setPlazas(int plazas) {
        if (plazas > 0) this.plazas = plazas;
    }

    // ----- Métodos del ejercicio -----

    public void avanzar(int km) {
        if (km > 0) {
            kilometros += km;
            System.out.println("El coche avanza " + km + " km.");
        } else {
            System.out.println("No se puede avanzar con km <= 0.");
        }
    }

    public void tunear(String nuevoColor) {
        if (nuevoColor != null && !nuevoColor.isBlank()) {
            color = nuevoColor;
            System.out.println("Coche tuneado. Nuevo color: " + color);
        } else {
            System.out.println("Color no válido.");
        }
    }

    public void matricular(String nuevaMatricula) {
        if (nuevaMatricula == null || nuevaMatricula.isBlank()) {
            System.out.println("Matrícula no válida.");
            return;
        }

        if (matricula == null) {
            matricula = nuevaMatricula;
            System.out.println("Coche matriculado con: " + matricula);
        } else {
            System.out.println("El coche ya estaba matriculado: " + matricula);
        }
    }

    // Para mostrar datos del coche
    public String caracteristicas() {
        String m = (matricula == null) ? "SIN MATRICULAR" : matricula;
        String mod = (modelo == null || modelo.isBlank()) ? "SIN MODELO" : modelo;

        return ""
            + "Matricula: " + m + "\n"
            + "Marca: " + marca + "\n"
            + "Modelo: " + mod + "\n"
            + "Color: " + color + "\n"
            + "Techo solar: " + (techoSolar ? "SI" : "NO") + "\n"
            + "Kilometros: " + kilometros + "\n"
            + "Puertas: " + puertas + "\n"
            + "Plazas: " + plazas + "\n";
    }
}
