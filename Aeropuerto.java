import java.util.*;

class Ciudad {
    String nombre;
    int tiempoEspera; // Tiempo de espera antes de despegar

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
        // Lista de ciudades con sus tiempos de espera
        List<Ciudad> ciudades = new ArrayList<>();
        ciudades.add(new Ciudad("Barranquilla", 20));
        ciudades.add(new Ciudad("Medellín", 15));
        ciudades.add(new Ciudad("Bogotá", 25));
        ciudades.add(new Ciudad("Santiago de Chile", 30));

        // 1. ORDENAMIENTO BURBUJA por tiempo de espera
        for (int i = 0; i < ciudades.size() - 1; i++) {
            for (int j = 0; j < ciudades.size() - i - 1; j++) {
                if (ciudades.get(j).tiempoEspera > ciudades.get(j + 1).tiempoEspera) {
                    // Intercambio
                    Ciudad temp = ciudades.get(j);
                    ciudades.set(j, ciudades.get(j + 1));
                    ciudades.set(j + 1, temp);
                }
            }
        }

        System.out.println("Ciudades ordenadas por tiempo de espera:");
        for (Ciudad c : ciudades) {
            System.out.println(c);
        }

        // 2. USO DE COLA (FIFO)
        Queue<Ciudad> cola = new LinkedList<>(ciudades);

        System.out.println("\nDespachando aviones según su tiempo de espera:");
        while (!cola.isEmpty()) {
            Ciudad c = cola.poll(); // Saca el primero en la cola
            System.out.println("Avión en " + c.nombre + " despega después de esperar " + c.tiempoEspera + " minutos.");
        }
    }
}
