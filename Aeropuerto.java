import java.util.*;

class Ciudad {
    String nombre;
    int tiempoEspera;

    public Ciudad(String nombre, int tiempoEspera) {
        this.nombre = nombre;
        this.tiempoEspera = tiempoEspera;
    }

    @Override
    public String toString() {
        return nombre + " (espera: " + tiempoEspera + " min)";
    }
}

public class Aeropuerto {
    public static void main(String[] args) {
        List<Ciudad> ciudades = new ArrayList<>();
        ciudades.add(new Ciudad("Barranquilla", 20));
        ciudades.add(new Ciudad("Medellín", 15));
        ciudades.add(new Ciudad("Bogotá", 25));
        ciudades.add(new Ciudad("Santiago de Chile", 30));

        // 1. Ordenamiento con Merge Sort
        List<Ciudad> ordenadas = mergeSort(ciudades);

        System.out.println("Ciudades ordenadas por tiempo de espera (Merge Sort):");
        for (Ciudad c : ordenadas) {
            System.out.println(c);
        }

        // 2. Uso de cola FIFO
        Queue<Ciudad> cola = new LinkedList<>(ordenadas);

        System.out.println("\nDespachando aviones según su tiempo de espera:");
        while (!cola.isEmpty()) {
            Ciudad c = cola.poll();
            System.out.println("Avión en " + c.nombre +
                               " despega después de esperar " + c.tiempoEspera + " minutos.");
        }
    }

    // Algoritmo Merge Sort
    public static List<Ciudad> mergeSort(List<Ciudad> lista) {
        if (lista.size() <= 1) {
            return lista;
        }

        int mitad = lista.size() / 2;
        List<Ciudad> izquierda = mergeSort(lista.subList(0, mitad));
        List<Ciudad> derecha = mergeSort(lista.subList(mitad, lista.size()));

        return merge(izquierda, derecha);
    }

    private static List<Ciudad> merge(List<Ciudad> izquierda, List<Ciudad> derecha) {
        List<Ciudad> resultado = new ArrayList<>();
        int i = 0, j = 0;

        while (i < izquierda.size() && j < derecha.size()) {
            if (izquierda.get(i).tiempoEspera <= derecha.get(j).tiempoEspera) {
                resultado.add(izquierda.get(i));
                i++;
            } else {
                resultado.add(derecha.get(j));
                j++;
            }
        }

        // Agregar lo que falte
        while (i < izquierda.size()) {
            resultado.add(izquierda.get(i));
            i++;
        }
        while (j < derecha.size()) {
            resultado.add(derecha.get(j));
            j++;
        }

        return resultado;
    }
}
