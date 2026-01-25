public class Fabrica {
    public static void main(String[] args) {
        Coche c1 = new Coche();
        Coche c2 = new Coche("1234ABC");
        Coche c3 = new Coche("BMW", "X5", "NEGRO");

        System.out.println("Constructores Ok");
    }
}