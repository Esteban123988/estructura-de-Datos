public class RecursionCola {

    // Función recursiva de cola
    static int sumTail(int[] arr, int size, int acc) {
        if (size == 0) return acc; 
        return sumTail(arr, size - 1, acc + arr[size - 1]);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};

        // Aquí yo mismo debo darle el acumulador inicial
        int resultado = sumTail(arr, arr.length, 0);

        System.out.println("Suma = " + resultado);
    }
}
