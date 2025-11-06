public class Automoviles {

    String marca;
    String modelo;
    int anio;

    public Automoviles(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }


    public String toString() {
        return "La marca del carro es " + marca + ", modelo es " + modelo + ", del año " + anio;
    }

    void tipoCombustible() {
        System.out.println("Este carro usa diesel");
    }
}
