import java.util.Arrays;

public class MainDeportista {

    public static void main(String[] args) {
        Futbolista[] futbolistas = {
                new Futbolista("Lucía", 12),
                new Futbolista("Carlos", 18),
                new Futbolista("Marta", 7)
        };

        Arrays.sort(futbolistas);
        System.out.println("Futbolistas ordenados (más a menos goles): " + Arrays.toString(futbolistas));
        System.out.println();

        Ciclista ciclistaPablo = new Ciclista("Pablo", 250.0);
        Ciclista ciclistaAna = new Ciclista("Ana", 125.0);

        Exportable[] exportables = {
                futbolistas[1], // Carlos (18 goles -> 54.0)
                futbolistas[0], // Lucía (12 goles -> 36.0)
                ciclistaPablo,  // Pablo (250.0 km -> 25.0)
                ciclistaAna     // Ana (125.0 km -> 12.5)
        };

        System.out.println("Exportación de elementos:");
        for (Exportable item : exportables) {
            System.out.println(item.exportar());
        }

        System.out.println();

        Futbolista lucia = new Futbolista("Lucía", 12);
        Ciclista pablo = new Ciclista("Pablo", 250.0);
        System.out.println("Comprobación Lucía: " + lucia.exportar());
        System.out.println("Comprobación Pablo: " + pablo.exportar());
    }
}
