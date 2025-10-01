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

public class AeropuertoDespacho {
    public static void main(String[] args) {
        // Lista inicial ORDENADA
        List<Ciudad> ciudades = new ArrayList<>();
        ciudades.add(new Ciudad("Medellín", 15));
        ciudades.add(new Ciudad("Barranquilla", 20));
        ciudades.add(new Ciudad("Bogotá", 25));
        ciudades.add(new Ciudad("Santiago de Chile", 30));

        System.out.println("Lista inicial ordenada:");
        imprimirLista(ciudades);

        // Insertamos un nuevo avión/ciudad
        Ciudad nueva = new Ciudad("Santa Marta", 22);
        insertarOrdenado(ciudades, nueva);

        System.out.println("\nLista después de insertar " + nueva.nombre + ":");
        imprimirLista(ciudades);

        // Crear cola FIFO con la lista ordenada
        Queue<Ciudad> cola = new LinkedList<>(ciudades);

        // Despachar aviones
        System.out.println("\nDespachando aviones en orden:");
        while (!cola.isEmpty()) {
            Ciudad c = cola.poll(); // saca el primero
            System.out.println("Avión en " + c.nombre +
                               " despega después de esperar " + c.tiempoEspera + " minutos.");
        }
    }

    // Inserta manteniendo orden con búsqueda binaria
    public static void insertarOrdenado(List<Ciudad> lista, Ciudad nueva) {
        int izquierda = 0;
        int derecha = lista.size() - 1;

        while (izquierda <= derecha) {
            int mid = (izquierda + derecha) / 2;
            if (nueva.tiempoEspera < lista.get(mid).tiempoEspera) {
                derecha = mid - 1;
            } else {
                izquierda = mid + 1;
            }
        }
        lista.add(izquierda, nueva); // se inserta en la posición correcta
    }

    public static void imprimirLista(List<Ciudad> lista) {
        for (Ciudad c : lista) {
            System.out.println(c);
        }
    }
}
