public class Sentra extends Automoviles {


    public Sentra(String marca, String modelo, int anio) {
        super(marca, modelo, anio);
    }

    @Override
        void tipoCombustible() {
            System.out.println("El sentra es electrico");
        }


}
