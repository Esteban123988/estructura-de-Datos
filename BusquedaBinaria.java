import java.time.LocalDate;
import java.util.Scanner;

public class BusquedaBinaria {

    static class Persona implements Comparable<Persona> {
        private String nombre;
        private LocalDate fechaNac;

        public Persona(String nombre, LocalDate fechaNac) {
            this.nombre = nombre;
            this.fechaNac = fechaNac;
        }

        public String getNombre() {
            return nombre;
        }

        public LocalDate getFechaNac() {
            return fechaNac;
        }

        @Override
        public int compareTo(Persona otra) {
            return this.fechaNac.compareTo(otra.fechaNac);
        }

        @Override
        public String toString() {
            return nombre + " (" + fechaNac.getDayOfMonth() + "/" +
                   fechaNac.getMonthValue() + "/" + fechaNac.getYear() + ")";
        }
    }

    public static void main(String[] args) {
        Persona[] personas = {
            new Persona("Ana", LocalDate.of(2000, 5, 10)),
            new Persona("Luis", LocalDate.of(1998, 3, 20)),
            new Persona("Marta", LocalDate.of(2002, 7, 15)),
            new Persona("Carlos", LocalDate.of(1999, 12, 1)),
            new Persona("Elena", LocalDate.of(2001, 1, 25)),
            new Persona("Jorge", LocalDate.of(1997, 6, 8)),
            new Persona("Lucía", LocalDate.of(2003, 9, 30)),
            new Persona("Pedro", LocalDate.of(2000, 11, 5)),
            new Persona("Sofía", LocalDate.of(1996, 2, 14)),
            new Persona("Andrés", LocalDate.of(1995, 4, 19))
        };

        System.out.println("Personas antes de ordenar:");
        for (Persona p : personas) {
            System.out.println(p);
        }

        mergeSort(personas, 0, personas.length - 1);

        System.out.println("\nPersonas ordenadas por fecha de nacimiento:");
        for (Persona p : personas) {
            System.out.println(p);
        }

        // --- Búsqueda binaria por fecha ---
        Scanner sc = new Scanner(System.in);
        System.out.print("\nIngrese la fecha a buscar (dd/mm/aaaa): ");
        String entrada = sc.nextLine();
        String[] partes = entrada.split("/");

        LocalDate fechaBuscada = LocalDate.of(
            Integer.parseInt(partes[2]),  // año
            Integer.parseInt(partes[1]),  // mes
            Integer.parseInt(partes[0])   // día
        );

        int pos = busquedaBinariaFecha(personas, fechaBuscada);

        if (pos >= 0) {
            System.out.println("Persona encontrada: " + personas[pos]);
        } else {
            System.out.println("No se encontró a nadie con fecha " + entrada);
        }

        sc.close();
    }

    // 🔹 Merge Sort
    public static void mergeSort(Persona[] arr, int izq, int der) {
        if (izq < der) {
            int medio = (izq + der) / 2;

            mergeSort(arr, izq, medio);
            mergeSort(arr, medio + 1, der);

            merge(arr, izq, medio, der);
        }
    }

    public static void merge(Persona[] arr, int izq, int medio, int der) {
        int n1 = medio - izq + 1;
        int n2 = der - medio;

        Persona[] I = new Persona[n1];
        Persona[] D = new Persona[n2];

        for (int i = 0; i < n1; i++)
            I[i] = arr[izq + i];
        for (int j = 0; j < n2; j++)
            D[j] = arr[medio + 1 + j];

        int i = 0, j = 0, k = izq;

        while (i < n1 && j < n2) {
            if (I[i].compareTo(D[j]) <= 0) {
                arr[k] = I[i];
                i++;
            } else {
                arr[k] = D[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = I[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = D[j];
            j++;
            k++;
        }
    }

    // 🔹 Búsqueda Binaria por Fecha
    public static int busquedaBinariaFecha(Persona[] arr, LocalDate fecha) {
        int izq = 0, der = arr.length - 1;

        while (izq <= der) {
            int medio = (izq + der) / 2;
            int cmp = arr[medio].getFechaNac().compareTo(fecha);

            if (cmp == 0) {
                return medio; // encontrado
            } else if (cmp < 0) {
                izq = medio + 1; // buscar a la derecha
            } else {
                der = medio - 1; // buscar a la izquierda
            }
        }
        return -1; // no encontrado
    }
}