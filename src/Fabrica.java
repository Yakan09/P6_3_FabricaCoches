public class Fabrica {

    public static void main(String[] args) {

        Coche[] coches = new Coche[4];

        // Crear coches con distintos constructores
        coches[0] = new Coche();
        coches[1] = new Coche("1234ABC");
        coches[2] = new Coche("BMW", "X5", "NEGRO");
        coches[3] = new Coche("AUDI", "A3", "ROJO");

        System.out.println("=== COCHES INICIALES ===");
        for (Coche c : coches) {
            System.out.println(c.caracteristicas());
            System.out.println("------------------------");
        }

        // Acciones típicas del ejercicio
        System.out.println("=== ACCIONES ===");
        coches[0].matricular("5555DDD");
        coches[1].avanzar(120);
        coches[2].tunear("AZUL");
        coches[3].avanzar(50);

        System.out.println("\n=== COCHES DESPUÉS DE CAMBIOS ===");
        for (Coche c : coches) {
            System.out.println(c.caracteristicas());
            System.out.println("------------------------");
        }
    }
}
