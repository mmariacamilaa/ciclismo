package carrera.de.ciclismo;

public abstract class Ciclista {
    private final String nombre;
    private final int numero;
    private final int tiempoAcumulado;
    
    public Ciclista(String nombre, int numero) {
        this.nombre = nombre;
        this.numero = numero;
        this.tiempoAcumulado = 0;
    }

    public String getNombre() { return nombre; }
    public int getNumero() { return numero; }
    public int getTiempoAcumulado() { return tiempoAcumulado; }

    public void setTiempoAcumulado(int tiempoAcumulado) {
        if (tiempoAcumulado >= 0) {
            this.tiempoAcumulado = tiempoAcumulado;
        }

    /**
     *
     * @param minutos
     */
    public void acumularTiempo(int minutos) {
        this.tiempoAcumulado += minutos;
    }

    public void mostrarInfo() {
        System.out.println(nombre + " - #" + numero + " - Tiempo: " + tiempoAcumulado + " min");
    }

    public abstract double calcularRendimiento();
}

