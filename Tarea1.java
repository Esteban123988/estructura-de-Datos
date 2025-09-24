import java.time.LocalDate;

public class Tarea1 {

    // Clase Persona interna
    static class Persona implements Comparable<Persona> {
        private String nombre;
        private LocalDate fechaNac;

        public Persona(String nombre, LocalDate fechaNac) {
            this.nombre = nombre;
            this.fechaNac = fechaNac;
        }

        @Override
        public int compareTo(Persona otra) {
            return this.fechaNac.compareTo(otra.fechaNac);
        }

        @Override
        public String toString() {
            return nombre + " (" + fechaNac + ")";
        }
    }

    // Método principal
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

        burbuja(personas);

        for (Persona p : personas) {
            System.out.println(p);
        }
    }

    // Método burbuja
    public static void burbuja(Persona[] arr) {
        int n = arr.length;
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    Persona temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }
}
