public class Volkswagen extends Automoviles {

    public Volkswagen(String marca, String modelo, int anio) {
        super("volkswagen", "Virtus", 2025);
    }

    @Override
    void tipoCombustible() {
        System.out.println("El volkswagen usa gasolina");
    }
}
