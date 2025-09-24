import java.util.Comparator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Parcial1 {

    // Clase interna Producto
    class Producto implements Comparable<Producto> {
        String codigo;
        String descripcion;
        int cantidad;
        double precio;

        public Producto(String codigo, String descripcion, int cantidad, double precio) {
            this.codigo = codigo;
            this.descripcion = descripcion;
            this.cantidad = cantidad;
            this.precio = precio;
        }

        @Override
        public int compareTo(Producto otro) {
            return this.codigo.compareTo(otro.codigo);
        }

        @Override
        public String toString() {
            return codigo + " - " + descripcion + " - Cant: " + cantidad + " - Precio: $" + precio;
        }
    }

    // Nodo para lista enlazada
    class Nodo {
        Producto producto;
        Nodo siguiente;

        public Nodo(Producto p) {
            producto = p;
            siguiente = null;
        }
    }

    // Lista enlazada simple para productos
    class ListaEnlazada {
        Nodo cabeza;

        public void agregar(Producto p) {
            Nodo nuevo = new Nodo(p);
            if (cabeza == null) {
                cabeza = nuevo;
            } else {
                Nodo actual = cabeza;
                while (actual.siguiente != null) {
                    actual = actual.siguiente;
                }
                actual.siguiente = nuevo;
            }
        }

        public boolean eliminar(String codigo) {
            if (cabeza == null) return false;
            if (cabeza.producto.codigo.equals(codigo)) {
                cabeza = cabeza.siguiente;
                return true;
            }
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                if (actual.siguiente.producto.codigo.equals(codigo)) {
                    actual.siguiente = actual.siguiente.siguiente;
                    return true;
                }
                actual = actual.siguiente;
            }
            return false;
        }

        public Producto buscar(String codigo) {
            Nodo actual = cabeza;
            while (actual != null) {
                if (actual.producto.codigo.equals(codigo)) {
                    return actual.producto;
                }
                actual = actual.siguiente;
            }
            return null;
        }

        public int tamaño() {
            int cont = 0;
            Nodo actual = cabeza;
            while (actual != null) {
                cont++;
                actual = actual.siguiente;
            }
            return cont;
        }

        public Producto[] aArray() {
            Producto[] arr = new Producto[tamaño()];
            Nodo actual = cabeza;
            int i = 0;
            while (actual != null) {
                arr[i++] = actual.producto;
                actual = actual.siguiente;
            }
            return arr;
        }

        public void cargarDesdeArray(Producto[] arr) {
            cabeza = null;
            for (Producto p : arr) {
                agregar(p);
            }
        }

        public void imprimir() {
            Nodo actual = cabeza;
            while (actual != null) {
                System.out.println(actual.producto);
                actual = actual.siguiente;
            }
        }
    }

    // Comparadores para ordenar
    Comparator<Producto> porPrecio = (p1, p2) -> Double.compare(p1.precio, p2.precio);
    Comparator<Producto> porDescripcion = (p1, p2) -> p1.descripcion.compareTo(p2.descripcion);

    // Atributos del inventario
    ListaEnlazada productos = new ListaEnlazada();
    Stack<Producto> devoluciones = new Stack<>();
    Queue<Producto> reposiciones = new LinkedList<>();

    // Métodos inventario

    public void agregarProducto(String codigo, String descripcion, int cantidad, double precio) {
        Producto p = new Producto(codigo, descripcion, cantidad, precio);
        productos.agregar(p);
    }

    public boolean eliminarProducto(String codigo) {
        return productos.eliminar(codigo);
    }

    public Producto buscarProducto(String codigo) {
        return productos.buscar(codigo);
    }

    // QuickSort genérico para Producto[]
    private void quickSort(Producto[] arr, int inicio, int fin, Comparator<Producto> cmp) {
        if (inicio < fin) {
            int pi = particionar(arr, inicio, fin, cmp);
            quickSort(arr, inicio, pi - 1, cmp);
            quickSort(arr, pi + 1, fin, cmp);
        }
    }

    private int particionar(Producto[] arr, int inicio, int fin, Comparator<Producto> cmp) {
        Producto pivote = arr[fin];
        int i = inicio - 1;
        for (int j = inicio; j < fin; j++) {
            if (cmp.compare(arr[j], pivote) <= 0) {
                i++;
                Producto temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        Producto temp = arr[i + 1];
        arr[i + 1] = arr[fin];
        arr[fin] = temp;
        return i + 1;
    }

    public void ordenarPorCodigo() {
        Producto[] arr = productos.aArray();
        quickSort(arr, 0, arr.length - 1, Comparator.naturalOrder());
        productos.cargarDesdeArray(arr);
    }

    public void ordenarPorPrecio() {
        Producto[] arr = productos.aArray();
        quickSort(arr, 0, arr.length - 1, porPrecio);
        productos.cargarDesdeArray(arr);
    }

    public void ordenarPorDescripcion() {
        Producto[] arr = productos.aArray();
        quickSort(arr, 0, arr.length - 1, porDescripcion);
        productos.cargarDesdeArray(arr);
    }

    // Devoluciones (pila)
    public void agregarDevolucion(String codigo, String descripcion, int cantidad, double precio) {
        devoluciones.push(new Producto(codigo, descripcion, cantidad, precio));
    }

    public Producto procesarDevolucion() {
        if (devoluciones.isEmpty()) return null;
        return devoluciones.pop();
    }

    // Reposiciones (cola)
    public void agregarReposicion(String codigo, String descripcion, int cantidad, double precio) {
        reposiciones.offer(new Producto(codigo, descripcion, cantidad, precio));
    }

    public Producto procesarReposicion() {
        return reposiciones.poll();
    }

    // Mostrar inventario
    public void mostrarInventario() {
        productos.imprimir();
    }

    // Método main para pruebas
    public static void main(String[] args) {
        Parcial1 inventario = new Parcial1();

        inventario.agregarProducto("P001", "Teclado", 10, 25.50);
        inventario.agregarProducto("P002", "Mouse", 20, 15.00);
        inventario.agregarProducto("P003", "Monitor", 5, 150.75);

        System.out.println("=== Inventario Inicial ===");
        inventario.mostrarInventario();

        System.out.println("\n=== Ordenado por Precio ===");
        inventario.ordenarPorPrecio();
        inventario.mostrarInventario();

        System.out.println("\n=== Buscando producto P002 ===");
        Producto buscado = inventario.buscarProducto("P002");
        System.out.println(buscado != null ? buscado : "Producto no encontrado");

        System.out.println("\n=== Agregando devolución ===");
        inventario.agregarDevolucion("P004", "Webcam", 1, 45.00);
        Producto devuelto = inventario.procesarDevolucion();
        System.out.println("Procesando devolución: " + devuelto);

        System.out.println("\n=== Agregando reposición ===");
        inventario.agregarReposicion("P005", "Audífonos", 15, 30.00);
        Producto repuesto = inventario.procesarReposicion();
        System.out.println("Procesando reposición: " + repuesto);

        System.out.println("\n=== Eliminando producto P001 ===");
        inventario.eliminarProducto("P001");
        inventario.mostrarInventario();
    }
}