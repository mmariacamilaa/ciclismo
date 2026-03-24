
public class Contrarrelojista {
class contrarrelojista extends Ciclista {
    private final double aerodinamica;

    public contrarrelojista(String nombre, int numero, double aerodinamica) {
        super(nombre ,numero);
        this.aerodinamica = aerodinamica;
    }

    @Override
    public double calcularRendimiento() {
        return aerodinamica * 100;
    }

    public void mantenerRitmo() {
        System.out.println(getNombre() + " mantiene un ritmo constante en la contrarreloj!");
    }

        private String getNombre() {
   }
}
}
