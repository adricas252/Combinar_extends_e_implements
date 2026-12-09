public class Futbolista extends Deportista implements Comparable<Futbolista>, Exportable {

    private final int goles;

    public Futbolista(String nombre, int goles) {
        super(nombre);
        if (goles < 0) {
            throw new IllegalArgumentException("Los goles no pueden ser negativos.");
        }
        this.goles = goles;
    }

    public int getGoles() {
        return goles;
    }

    @Override
    public double calcularPuntuacion() {
        return goles * 3.0;
    }

    @Override
    public int compareTo(Futbolista otro) {
        return Integer.compare(otro.goles, this.goles); // de más a menos goles
    }

    @Override
    public String exportar() {
        return getNombre() + ";" + calcularPuntuacion();
    }

    @Override
    public String toString() {
        return getNombre() + " (" + goles + " goles, puntos: " + calcularPuntuacion() + ")";
    }
}