package carrera.de.ciclismo;

public class Velocista {
    class velocista extends Ciclista {
    private final int velocidadMaxima;

    public velocista(String nombre, int numero, int velocidadMaxima) {
        super(nombre, numero);
        this.velocidadMaxima = velocidadMaxima;
    }

    @Override
    public double calcularRendimiento() {
        return (velocidadMaxima / 50.0) * 100;
    }

    public void esprintar() {
        System.out.println(getNombre() + " está realizando un esprint explosivo!");
    }
    }
}
