public class Ciclista extends Deportista implements Exportable {

    private final double kilometros;

    public Ciclista(String nombre, double kilometros) {
        super(nombre);
        if (kilometros < 0) {
            throw new IllegalArgumentException("Los kilómetros no pueden ser negativos.");
        }
        this.kilometros = kilometros;
    }

    public double getKilometros() {
        return kilometros;
    }

    @Override
    public double calcularPuntuacion() {
        return kilometros / 10.0;
    }

    @Override
    public String exportar() {
        return getNombre() + ";" + calcularPuntuacion();
    }

    @Override
    public String toString() {
        return getNombre() + " (" + kilometros + " km, puntos: " + calcularPuntuacion() + ")";
    }
}