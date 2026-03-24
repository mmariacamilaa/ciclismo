
import java.util.ArrayList;

public class Equipo {
 class equipo {
    private String nombre;
    private final ArrayList<Ciclista> ciclistas;

    public equipo(String nombre) {
        this.nombre = nombre;
        this.ciclistas = new ArrayList<>();
    }

    public void agregarCiclista(Ciclista c) {
        ciclistas.add(c);
    }

    public void mostrarEquipo() {
        System.out.println("Equipo: " + nombre);
        for (Ciclista c : ciclistas) {
            c.mostrarInfo();
        }
    }

    public double calcularTiempoTotalEquipo() {
        double total = 0;
        for (Ciclista c : ciclistas) {
            total += c.get.tiempoAcumulado();
        }
        return total;
    }

    public String getNombre() { return nombre; }
    public ArrayList<Ciclista> getCiclistas() { return ciclistas; }
}
   
}
